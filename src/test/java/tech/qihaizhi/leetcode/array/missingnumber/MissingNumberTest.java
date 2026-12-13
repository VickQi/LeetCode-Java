package tech.qihaizhi.leetcode.array.missingnumber;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MissingNumberTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("有序数组中的缺失数字")
    void shouldFindMissingNumber() {
        assertEquals(2, solution.missingNumber(new int[]{0, 1, 3}));
        assertEquals(8, solution.missingNumber(new int[]{0, 1, 2, 3, 4, 5, 6, 7, 9}));
        assertEquals(0, solution.missingNumber(new int[]{1}));
    }
}
