package tech.qihaizhi.leetcode.array.runningsum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class RunningSumTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("一维数组动态和")
    void shouldReturnRunningSum() {
        assertArrayEquals(new int[]{1, 3, 6, 10}, solution.runningSum(new int[]{1, 2, 3, 4}));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, solution.runningSum(new int[]{1, 1, 1, 1, 1}));
        assertArrayEquals(new int[]{3, 4, 6, 16, 17}, solution.runningSum(new int[]{3, 1, 2, 10, 1}));
    }
}
