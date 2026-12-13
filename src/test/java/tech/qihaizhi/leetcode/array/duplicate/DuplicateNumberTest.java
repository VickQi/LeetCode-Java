package tech.qihaizhi.leetcode.array.duplicate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DuplicateNumberTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("数组中重复的数字：返回任意一个重复值")
    void shouldFindAnyDuplicateNumber() {
        int result = solution.findRepeatNumber(new int[]{2, 3, 1, 0, 2, 5, 3});
        assertTrue(result == 2 || result == 3, "期望返回重复值 2 或 3，实际为 " + result);
    }
}
