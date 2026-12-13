package tech.qihaizhi.leetcode.complexity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 用已知复杂度的算法校准分析器，确保拟合与分类逻辑正确。
 * 这是性能测试，耗时较其他单元测试长。
 */
class ComplexityAnalyzerTest {

    @Test
    @DisplayName("线性扫描被识别为 O(N)")
    void shouldDetectLinear() {
        ComplexityResult result = ComplexityAnalyzer.analyze("linearSum", 1_000, 1 << 15,
                Inputs::randomIntArray,
                array -> {
                    long sum = 0;
                    for (int value : array) {
                        sum += value;
                    }
                    return sum;
                });
        assertEquals(Complexity.LINEAR, result.complexity(),
                () -> "实际拟合指数 " + result.exponent());
    }

    @Test
    @DisplayName("冒泡排序被识别为 O(N^2)")
    void shouldDetectQuadratic() {
        ComplexityResult result = ComplexityAnalyzer.analyze("bubbleSort", 256, 4_096,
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
                });
        assertEquals(Complexity.QUADRATIC, result.complexity(),
                () -> "实际拟合指数 " + result.exponent());
    }

    @Test
    @DisplayName("二分查找被识别为亚线性")
    void shouldDetectSubLinear() {
        ComplexityResult result = ComplexityAnalyzer.analyze("binarySearch", 1_000, 1 << 20,
                Inputs::sortedIntArray,
                array -> {
                    int target = array.length - 1;
                    int low = 0;
                    int high = array.length - 1;
                    while (low <= high) {
                        int mid = (low + high) >>> 1;
                        if (array[mid] == target) {
                            return mid;
                        }
                        if (array[mid] < target) {
                            low = mid + 1;
                        } else {
                            high = mid - 1;
                        }
                    }
                    return -1;
                });
        assertTrue(result.complexity() == Complexity.LOGARITHMIC
                        || result.complexity() == Complexity.CONSTANT,
                () -> "二分查找应判为亚线性，实际 " + result.complexity()
                        + "，拟合指数 " + result.exponent());
    }
}
