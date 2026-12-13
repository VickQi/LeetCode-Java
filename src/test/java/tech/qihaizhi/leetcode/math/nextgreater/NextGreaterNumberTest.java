package tech.qihaizhi.leetcode.math.nextgreater;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NextGreaterNumberTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("下一个更大元素：重排数字得到最小的更大值")
    void shouldFindNextGreaterElement() {
        assertEquals(21, solution.nextGreaterElement(12));
        assertEquals(-1, solution.nextGreaterElement(21));
        assertEquals(1243, solution.nextGreaterElement(1234));
        assertEquals(230412, solution.nextGreaterElement(230241));
        assertEquals(-1, solution.nextGreaterElement(Integer.MAX_VALUE));
    }
}
