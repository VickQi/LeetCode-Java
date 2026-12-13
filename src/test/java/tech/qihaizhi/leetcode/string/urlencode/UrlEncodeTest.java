package tech.qihaizhi.leetcode.string.urlencode;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UrlEncodeTest {

    private static final String INPUT = "Mr John Smith    ";
    private static final String EXPECTED = "Mr%20John%20Smith";
    private static final String SPACES_ONLY = "               ";

    @Test
    @DisplayName("StringBuilderSolution：空格替换为 %20")
    void stringBuilderImplementation() {
        StringBuilderSolution solution = new StringBuilderSolution();
        assertEquals(EXPECTED, solution.replaceSpaces(INPUT, 13));
        assertEquals("%20%20%20%20%20", solution.replaceSpaces(SPACES_ONLY, 5));
    }

    @Test
    @DisplayName("CharArraySolution：空格替换为 %20")
    void charArrayImplementation() {
        CharArraySolution solution = new CharArraySolution();
        assertEquals(EXPECTED, solution.replaceSpaces(INPUT, 13));
        assertEquals("%20%20%20%20%20", solution.replaceSpaces(SPACES_ONLY, 5));
    }
}
