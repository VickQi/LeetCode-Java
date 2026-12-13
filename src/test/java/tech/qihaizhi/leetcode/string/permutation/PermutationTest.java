package tech.qihaizhi.leetcode.string.permutation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PermutationTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("判断两个字符串是否为字符重排（变位词）")
    void shouldDetectPermutation() {
        assertTrue(solution.CheckPermutation("abc", "bca"));
        assertFalse(solution.CheckPermutation("abc", "bad"));
        assertTrue(solution.CheckPermutation("a", "a"));
        assertFalse(solution.CheckPermutation("ab", "a"));
    }
}
