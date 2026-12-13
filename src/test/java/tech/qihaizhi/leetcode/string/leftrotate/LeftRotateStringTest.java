package tech.qihaizhi.leetcode.string.leftrotate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LeftRotateStringTest {

    @Test
    @DisplayName("StringBuilderSolution：字符串左旋转")
    void stringBuilderImplementation() {
        StringBuilderSolution solution = new StringBuilderSolution();
        assertEquals("cdefgab", solution.reverseLeftWords("abcdefg", 2));
        assertEquals("umghlrlose", solution.reverseLeftWords("lrloseumgh", 6));
    }

    @Test
    @DisplayName("SubStringSolution：字符串左旋转")
    void subStringImplementation() {
        SubStringSolution solution = new SubStringSolution();
        assertEquals("cdefgab", solution.reverseLeftWords("abcdefg", 2));
        assertEquals("umghlrlose", solution.reverseLeftWords("lrloseumgh", 6));
    }
}
