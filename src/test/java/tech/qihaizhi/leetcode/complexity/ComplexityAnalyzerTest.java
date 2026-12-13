package tech.qihaizhi.leetcode.complexity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 用一组已知复杂度的标准算法校准分析器。
 * <p>
 * 覆盖 8 个量级、21 种实现形态：
 * O(1) ×3、O(logN) ×2、O(√N) ×2、O(N) ×4、O(NlogN) ×2、O(N^2) ×4、O(N^3) ×1、O(2^N) ×3。
 * <p>
 * 属于性能测试，耗时明显长于普通单元测试。
 */
class ComplexityAnalyzerTest {

    @ParameterizedTest(name = "{0}")
    @MethodSource("calibrations")
    void shouldMatchKnownComplexity(Calibration calibration) {
        ComplexityResult result = ComplexityAnalyzer.analyze(
                calibration.name(),
                calibration.sizes(),
                calibration.inputFactory(),
                calibration.algorithm());

        if (calibration.allowFaster()) {
            // 亚线性算法耗时只有百纳秒级，计时噪声可能让它退化为更低量级
            assertTrue(result.complexity().compareTo(calibration.expected()) <= 0,
                    () -> "期望不高于 " + calibration.expected() + "，" + detail(result));
        } else {
            assertEquals(calibration.expected(), result.complexity(), () -> detail(result));
        }
    }

    static Stream<Calibration> calibrations() {
        List<Calibration> cases = new ArrayList<>();
        cases.addAll(constantCases());
        cases.addAll(logarithmicCases());
        cases.addAll(squareRootCases());
        cases.addAll(linearCases());
        cases.addAll(linearithmicCases());
        cases.addAll(quadraticCases());
        cases.addAll(cubicCases());
        cases.addAll(exponentialCases());
        return cases.stream();
    }

    private static List<Calibration> constantCases() {
        // 规模上限控制在 L1 缓存以内，避免缓存未命中把常数阶拉成增长曲线
        int[] sizes = doubling(1_000, 1 << 14);
        return List.of(
                new Calibration("常量: 取中间下标元素", Complexity.CONSTANT, sizes,
                        Inputs::randomIntArray,
                        array -> array[(array.length - 1) >>> 1], false),
                new Calibration("常量: 首尾元素相加", Complexity.CONSTANT, sizes,
                        Inputs::randomIntArray,
                        array -> array[0] + array[array.length - 1], false),
                new Calibration("常量: 长度参与的算术运算", Complexity.CONSTANT, sizes,
                        Inputs::randomIntArray,
                        array -> (long) array.length * array.length % 1_000_000_007L, false));
    }

    private static List<Calibration> logarithmicCases() {
        int[] sizes = doubling(1_000, 1 << 20);
        return List.of(
                new Calibration("对数: 二分查找命中", Complexity.LOGARITHMIC, sizes,
                        Inputs::sortedIntArray,
                        array -> binarySearch(array, array.length - 1), true),
                new Calibration("对数: 二分查找不命中", Complexity.LOGARITHMIC, sizes,
                        Inputs::sortedIntArray,
                        array -> binarySearch(array, Integer.MAX_VALUE), true));
    }

    private static List<Calibration> squareRootCases() {
        // √N 的内层循环很短，小规模耗时只有几十纳秒会被固定调用开销淹没，
        // 因此规模上限放大到 1<<20，并让每轮多做一组取模以提高信号强度
        int[] sizes = doubling(1_000, 1 << 20);
        return List.of(
                new Calibration("根号: 试除法判定质数", Complexity.SQUARE_ROOT, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int value = array.length + 1;
                            int divisors = 0;
                            for (int divisor = 2; (long) divisor * divisor <= value; divisor++) {
                                if (value % divisor == 0) {
                                    divisors++;
                                }
                                if ((value + 2) % divisor == 0) {
                                    divisors--;
                                }
                            }
                            return divisors;
                        }, false),
                new Calibration("根号: 按 sqrt(N) 步长跳跃累加", Complexity.SQUARE_ROOT, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int step = Math.max((int) Math.sqrt(array.length), 1);
                            long sum = 0;
                            for (int index = 0; index < array.length; index += step) {
                                sum += array[index];
                            }
                            return sum;
                        }, false));
    }

    private static List<Calibration> linearCases() {
        int[] sizes = doubling(1_000, 1 << 15);
        return List.of(
                new Calibration("线性: 单遍累加", Complexity.LINEAR, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            long sum = 0;
                            for (int value : array) {
                                sum += value;
                            }
                            return sum;
                        }, false),
                new Calibration("线性: 单遍求最大值", Complexity.LINEAR, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int max = Integer.MIN_VALUE;
                            for (int value : array) {
                                if (value > max) {
                                    max = value;
                                }
                            }
                            return max;
                        }, false),
                new Calibration("线性: 快慢指针统计相邻变化", Complexity.LINEAR, sizes,
                        Inputs::sortedIntArray,
                        array -> {
                            int changes = 0;
                            for (int fast = 1, slow = 0; fast < array.length; fast++) {
                                if (array[fast] != array[slow]) {
                                    changes++;
                                    slow = fast;
                                }
                            }
                            return changes;
                        }, false),
                new Calibration("线性: 固定桶计数", Complexity.LINEAR, sizes,
                        Inputs::randomIndexArray,
                        array -> {
                            // 桶数组大小与规模无关，避免分配路径变化引入非线性开销
                            int[] buckets = new int[256];
                            for (int value : array) {
                                buckets[value & 255]++;
                            }
                            return buckets[0];
                        }, false));
    }

    private static List<Calibration> linearithmicCases() {
        // 规模卡在 L1 内：NlogN 的每次访问都分散在更大地址空间，
        // 规模再大就会叠加缓存未命中，把拟合指数从 1.1 抬到 1.5
        int[] sizes = doubling(512, 1 << 13);
        return List.of(
                new Calibration("线性对数: 每个元素各做一次二分查找", Complexity.LINEARITHMIC, sizes,
                        Inputs::sortedIntArray,
                        array -> {
                            long hits = 0;
                            for (int i = 0; i < array.length; i++) {
                                hits += binarySearch(array, i);
                            }
                            return hits;
                        }, false),
                new Calibration("线性对数: 原地堆排序", Complexity.LINEARITHMIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int[] values = array.clone();
                            int n = values.length;
                            for (int i = n / 2 - 1; i >= 0; i--) {
                                siftDown(values, i, n);
                            }
                            for (int end = n - 1; end > 0; end--) {
                                int tmp = values[0];
                                values[0] = values[end];
                                values[end] = tmp;
                                siftDown(values, 0, end);
                            }
                            return values[0];
                        }, false));
    }

    private static List<Calibration> quadraticCases() {
        int[] sizes = doubling(256, 4_096);
        return List.of(
                new Calibration("平方: 冒泡排序", Complexity.QUADRATIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int[] values = array.clone();
                            for (int i = 0; i < values.length; i++) {
                                for (int j = 0; j < values.length - i - 1; j++) {
                                    if (values[j] > values[j + 1]) {
                                        int tmp = values[j];
                                        values[j] = values[j + 1];
                                        values[j + 1] = tmp;
                                    }
                                }
                            }
                            return values[0];
                        }, false),
                new Calibration("平方: 选择排序", Complexity.QUADRATIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int[] values = array.clone();
                            for (int i = 0; i < values.length; i++) {
                                int minIndex = i;
                                for (int j = i + 1; j < values.length; j++) {
                                    if (values[j] < values[minIndex]) {
                                        minIndex = j;
                                    }
                                }
                                int tmp = values[minIndex];
                                values[minIndex] = values[i];
                                values[i] = tmp;
                            }
                            return values[0];
                        }, false),
                new Calibration("平方: 插入排序", Complexity.QUADRATIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int[] values = array.clone();
                            for (int i = 1; i < values.length; i++) {
                                int current = values[i];
                                int j = i - 1;
                                while (j >= 0 && values[j] > current) {
                                    values[j + 1] = values[j];
                                    j--;
                                }
                                values[j + 1] = current;
                            }
                            return values[0];
                        }, false),
                new Calibration("平方: 双重循环统计逆序对", Complexity.QUADRATIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            long inversions = 0;
                            for (int i = 0; i < array.length; i++) {
                                for (int j = i + 1; j < array.length; j++) {
                                    if (array[i] > array[j]) {
                                        inversions++;
                                    }
                                }
                            }
                            return inversions;
                        }, false));
    }

    private static List<Calibration> cubicCases() {
        int[] sizes = doubling(32, 256);
        return List.of(
                new Calibration("立方: 三重循环累加", Complexity.CUBIC, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int n = array.length;
                            long sum = 0;
                            for (int i = 0; i < n; i++) {
                                for (int j = 0; j < n; j++) {
                                    for (int k = 0; k < n; k++) {
                                        sum += array[k];
                                    }
                                }
                            }
                            return sum;
                        }, false));
    }

    private static List<Calibration> exponentialCases() {
        // 规模每加 2 耗时约乘 4，无法翻倍递增，必须自定义规模序列
        int[] sizes = {10, 12, 14, 16, 18, 20};
        return List.of(
                new Calibration("指数: 子集枚举", Complexity.EXPONENTIAL, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            int limit = 1 << array.length;
                            long total = 0;
                            for (int mask = 0; mask < limit; mask++) {
                                total += mask & 1;
                            }
                            return total;
                        }, false),
                new Calibration("指数: 朴素递归斐波那契", Complexity.EXPONENTIAL, sizes,
                        Inputs::randomIntArray,
                        array -> naiveFibonacci(array.length), false),
                new Calibration("指数: 汉诺塔递归移动", Complexity.EXPONENTIAL, sizes,
                        Inputs::randomIntArray,
                        array -> {
                            long[] moves = {0};
                            hanoi(array.length, moves);
                            return moves[0];
                        }, false));
    }

    private static int binarySearch(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    private static void siftDown(int[] values, int root, int end) {
        while (true) {
            int left = root * 2 + 1;
            if (left >= end) {
                return;
            }
            int largest = left;
            int right = left + 1;
            if (right < end && values[right] > values[left]) {
                largest = right;
            }
            if (values[root] >= values[largest]) {
                return;
            }
            int tmp = values[root];
            values[root] = values[largest];
            values[largest] = tmp;
            root = largest;
        }
    }

    private static long naiveFibonacci(int n) {
        return n < 2 ? n : naiveFibonacci(n - 1) + naiveFibonacci(n - 2);
    }

    private static void hanoi(int disks, long[] moves) {
        if (disks == 0) {
            return;
        }
        moveTower(disks, moves);
    }

    private static void moveTower(int disks, long[] moves) {
        if (disks == 0) {
            return;
        }
        moveTower(disks - 1, moves);
        moves[0]++;
        moveTower(disks - 1, moves);
    }

    private static int[] doubling(int minSize, int maxSize) {
        List<Integer> sizes = new ArrayList<>();
        for (int size = minSize; size <= maxSize; size <<= 1) {
            sizes.add(size);
        }
        return sizes.stream().mapToInt(Integer::intValue).toArray();
    }

    private static String detail(ComplexityResult result) {
        return "实际判定 " + result.complexity()
                + "，拟合指数 " + String.format("%.2f", result.exponent());
    }

    /**
     * 一个校准用例：一份已知复杂度的标准算法及其采样规模。
     */
    private record Calibration(String name,
                               Complexity expected,
                               int[] sizes,
                               IntFunction<int[]> inputFactory,
                               ToLongFunction<int[]> algorithm,
                               boolean allowFaster) {

        @Override
        public String toString() {
            return name;
        }
    }
}
