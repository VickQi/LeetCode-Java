package tech.qihaizhi.leetcode.array.pivotindex;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PivotIndexTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("寻找数组的中心下标")
    void shouldFindPivotIndex() {
        assertEquals(3, solution.pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));
        assertEquals(-1, solution.pivotIndex(new int[]{1, 2, 3}));
        assertEquals(0, solution.pivotIndex(new int[]{2, 1, -1}));
    }
}
