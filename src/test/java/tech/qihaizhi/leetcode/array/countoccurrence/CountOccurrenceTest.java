package tech.qihaizhi.leetcode.array.countoccurrence;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CountOccurrenceTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("统计数字在排序数组中出现的次数")
    void shouldCountOccurrence() {
        int[] nums = {5, 7, 7, 8, 8, 10};
        assertEquals(2, solution.search(nums, 8));
        assertEquals(0, solution.search(nums, 6));
        assertEquals(1, solution.search(nums, 10));
    }
}
