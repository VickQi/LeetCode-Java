package tech.qihaizhi.leetcode.complexity;

import java.util.List;

/**
 * 一次复杂度分析的结果。
 *
 * @param name     被分析的算法名称
 * @param complexity 拟合后映射出的复杂度量级
 * @param exponent 对数回归得到的增长指数，等于 1 表示线性、等于 2 表示平方
 * @param samples  各输入规模下的实测耗时
 */
public record ComplexityResult(String name, Complexity complexity, double exponent,
                               List<Sample> samples) {

    /**
     * 单个规模下的测量结果。
     *
     * @param size         输入规模
     * @param nanosPerRun  单次执行的平均耗时（纳秒）
     */
    public record Sample(int size, long nanosPerRun) {
    }

    public String summary() {
        Sample first = samples.get(0);
        Sample last = samples.get(samples.size() - 1);
        return String.format("%s 当前复杂度:%s [拟合指数 %.2f, 规模 %d..%d, 耗时 %s..%s]",
                name, complexity.notation(), exponent,
                first.size(), last.size(),
                formatNanos(first.nanosPerRun()), formatNanos(last.nanosPerRun()));
    }

    private static String formatNanos(long nanos) {
        if (nanos < 1_000L) {
            return nanos + "ns";
        }
        if (nanos < 1_000_000L) {
            return String.format("%.1fus", nanos / 1_000.0);
        }
        if (nanos < 1_000_000_000L) {
            return String.format("%.1fms", nanos / 1_000_000.0);
        }
        return String.format("%.2fs", nanos / 1_000_000_000.0);
    }
}
