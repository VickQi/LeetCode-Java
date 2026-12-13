package tech.qihaizhi.leetcode.string.isomorphic;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IsomorphicStringTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("判断两个字符串是否同构")
    void shouldDetectIsomorphicStrings() {
        assertTrue(solution.isIsomorphic("egg", "add"));
        assertFalse(solution.isIsomorphic("foo", "bar"));
        assertTrue(solution.isIsomorphic("paper", "title"));
        assertFalse(solution.isIsomorphic("badc", "baba"));
    }
}
