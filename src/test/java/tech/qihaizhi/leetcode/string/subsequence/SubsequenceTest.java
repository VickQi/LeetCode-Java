package tech.qihaizhi.leetcode.string.subsequence;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SubsequenceTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("判断 s 是否为 t 的子序列")
    void shouldDetectSubsequence() {
        assertTrue(solution.isSubsequence("abc", "ahbgdc"));
        assertFalse(solution.isSubsequence("axc", "ahbgdc"));
        assertFalse(solution.isSubsequence("b", "c"));
        assertFalse(solution.isSubsequence("aaaaaa", "bbaaaa"));
        assertTrue(solution.isSubsequence("", "abc"));
    }
}
