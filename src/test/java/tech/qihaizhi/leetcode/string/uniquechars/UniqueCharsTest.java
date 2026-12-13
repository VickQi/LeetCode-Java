package tech.qihaizhi.leetcode.string.uniquechars;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UniqueCharsTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("字符串中的字符是否唯一")
    void shouldDetectUniqueChars() {
        assertFalse(solution.isUnique("leetcode"));
        assertTrue(solution.isUnique("abc"));
        assertTrue(solution.isUnique(""));
        assertFalse(solution.isUnique("abca"));
        assertFalse(solution.isUnique("aAbBcCdDeEfFgGhHiIjJkKlLmMnNoOpPqQrRsStTuUvVwWxXyYzZ"));
    }
}
