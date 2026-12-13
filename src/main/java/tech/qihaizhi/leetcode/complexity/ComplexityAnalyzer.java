package tech.qihaizhi.leetcode.complexity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.ToLongFunction;

/**
 * 经验复杂度分析器。
 *
 * <p>时间复杂度的精确静态判定在理论上不可行（可归约为停机问题），
 * 因此这里采用实测法：在成倍递增的输入规模上计时，对 log(耗时) 与 log(规模) 做最小二乘，
 * 拟合出的斜率即增长指数 p，再映射到 {@link Complexity}。
 *
 * <p>限制：
 * <ul>
 *   <li>O(N) 与 O(NlogN) 的指数只差约 0.07~0.15，受测量噪声影响存在误判可能</li>
 *   <li>结果依赖 JVM 预热与机器负载，分析前会做多轮预热</li>
 *   <li>只反映渐近趋势，常数项极大的算法在可测规模内可能被低估</li>
 *   <li>内存分配密集型的算法（每次调用大量 new 对象）会被 GC 拉高指数，不建议用本工具</li>
 * </ul>
 */
public final class ComplexityAnalyzer {

    private static final int DEFAULT_MIN_SIZE = 1_000;
    private static final int DEFAULT_MAX_SIZE = 1 << 20;
    private static final int MIN_SAMPLES = 4;
    private static final int WARMUP_ROUNDS = 3;
    private static final int TRIAL_ROUNDS = 3;
    private static final long TARGET_BATCH_NANOS = 5_000_000L;
    private static final long SINGLE_RUN_BUDGET_NANOS = 100_000_000L;
    private static final int MAX_ROUNDS = 1 << 20;

    /**
     * 防止 JIT 把被测调用当作死代码消除。
     */
    private static long sink;

    private ComplexityAnalyzer() {
    }

    public static <T> ComplexityResult analyze(String name, IntFunction<T> inputFactory,
                                               ToLongFunction<T> algorithm) {
        return analyze(name, doublingSizes(DEFAULT_MIN_SIZE, DEFAULT_MAX_SIZE), inputFactory, algorithm);
    }

    public static <T> ComplexityResult analyze(String name, int minSize, int maxSize,
                                               IntFunction<T> inputFactory,
                                               ToLongFunction<T> algorithm) {
        return analyze(name, doublingSizes(minSize, maxSize), inputFactory, algorithm);
    }

    /**
     * 使用自定义的规模序列。
     * 指数级算法无法按翻倍递增采样（规模翻一倍，耗时连乘），需要用这种方式指定，
     * 例如 {@code {10, 12, 14, 16, 18, 20}}。
     */
    public static <T> ComplexityResult analyze(String name, int[] sizes,
                                               IntFunction<T> inputFactory,
                                               ToLongFunction<T> algorithm) {
        List<ComplexityResult.Sample> samples = new ArrayList<>();
        for (int size : sizes) {
            T input = inputFactory.apply(size);
            long nanosPerRun = measure(input, algorithm);
            samples.add(new ComplexityResult.Sample(size, nanosPerRun));
            if (nanosPerRun > SINGLE_RUN_BUDGET_NANOS) {
                break;
            }
        }
        if (samples.size() < MIN_SAMPLES) {
            throw new IllegalStateException(
                    name + " 仅采集到 " + samples.size() + " 个规模点，不足以拟合复杂度");
        }
        double exponent = fitExponent(samples);
        return new ComplexityResult(name, classify(exponent, samples), exponent, List.copyOf(samples));
    }

    private static int[] doublingSizes(int minSize, int maxSize) {
        List<Integer> sizes = new ArrayList<>();
        for (int size = minSize; size <= maxSize; size <<= 1) {
            sizes.add(size);
        }
        return sizes.stream().mapToInt(Integer::intValue).toArray();
    }

    static long sinkValue() {
        return sink;
    }

    private static <T> long measure(T input, ToLongFunction<T> algorithm) {
        for (int i = 0; i < WARMUP_ROUNDS; i++) {
            sink ^= algorithm.applyAsLong(input);
        }
        long best = Long.MAX_VALUE;
        for (int trial = 0; trial < TRIAL_ROUNDS; trial++) {
            best = Math.min(best, measureBatch(input, algorithm));
        }
        return best;
    }

    /**
     * 反复执行直到单轮批次达到目标时长，返回单次执行的平均耗时。
     * 多次试验取最小值可以避开 GC 与调度抖动。
     */
    private static <T> long measureBatch(T input, ToLongFunction<T> algorithm) {
        int rounds = 1;
        while (true) {
            long start = System.nanoTime();
            for (int i = 0; i < rounds; i++) {
                sink ^= algorithm.applyAsLong(input);
            }
            long elapsed = System.nanoTime() - start;
            if (elapsed >= TARGET_BATCH_NANOS || rounds >= MAX_ROUNDS) {
                return Math.max(elapsed / rounds, 1L);
            }
            rounds <<= 1;
        }
    }

    /**
     * 最小二乘拟合 log(t) = a + p * log(n) 中的斜率 p。
     * 耗时低于 200ns 的采样点受计时器分辨率影响大，优先剔除。
     */
    private static double fitExponent(List<ComplexityResult.Sample> samples) {
        List<ComplexityResult.Sample> stable = new ArrayList<>();
        for (ComplexityResult.Sample sample : samples) {
            if (sample.nanosPerRun() >= 200L) {
                stable.add(sample);
            }
        }
        List<ComplexityResult.Sample> used = stable.size() >= 3 ? stable : samples;

        int count = used.size();
        double sumX = 0;
        double sumY = 0;
        double sumXX = 0;
        double sumXY = 0;
        for (ComplexityResult.Sample sample : used) {
            double x = Math.log(sample.size());
            double y = Math.log(sample.nanosPerRun());
            sumX += x;
            sumY += y;
            sumXX += x * x;
            sumXY += x * y;
        }
        double denominator = count * sumXX - sumX * sumX;
        if (denominator == 0) {
            return 0;
        }
        return (count * sumXY - sumX * sumY) / denominator;
    }

    private static Complexity classify(double exponent, List<ComplexityResult.Sample> samples) {
        ComplexityResult.Sample first = samples.get(0);
        ComplexityResult.Sample last = samples.get(samples.size() - 1);
        // 耗时几十纳秒时拟合指数完全被噪声支配，改用首末规模的实际增长比判定更稳
        double growth = (double) last.nanosPerRun() / Math.max(first.nanosPerRun(), 1L);
        if (growth < 1.4) {
            return Complexity.CONSTANT;
        }
        if (exponent < 0.35) {
            return Complexity.LOGARITHMIC;
        }
        if (exponent < 0.68) {
            return Complexity.SQUARE_ROOT;
        }
        if (exponent < 1.15) {
            return Complexity.LINEAR;
        }
        if (exponent < 1.70) {
            return Complexity.LINEARITHMIC;
        }
        if (exponent < 2.55) {
            return Complexity.QUADRATIC;
        }
        if (exponent < 3.5) {
            return Complexity.CUBIC;
        }
        return Complexity.EXPONENTIAL;
    }
}
