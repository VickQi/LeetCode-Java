package tech.qihaizhi.leetcode.array.concatenation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ArrayConcatenationTest {

    @Test
    @DisplayName("数组串联：结果长度为原数组两倍，前后两段相同")
    void shouldConcatenateArrayWithItself() {
        assertArrayEquals(new int[]{1, 2, 1, 1, 2, 1},
                Solution.getConcatenation(new int[]{1, 2, 1}));
        assertArrayEquals(new int[]{1, 3, 2, 1, 1, 3, 2, 1},
                Solution.getConcatenation(new int[]{1, 3, 2, 1}));
    }
}
