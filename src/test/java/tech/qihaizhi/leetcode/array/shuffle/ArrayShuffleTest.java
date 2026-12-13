package tech.qihaizhi.leetcode.array.shuffle;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ArrayShuffleTest {

    @Test
    @DisplayName("数组重排：前 n 个与后 n 个元素交替排列")
    void shouldInterleaveTheTwoHalves() {
        assertArrayEquals(new int[]{2, 3, 5, 4, 1, 7},
                Main.Solution.shuffle(new int[]{2, 5, 1, 3, 4, 7}, 3));
        assertArrayEquals(new int[]{1, 2, 3, 4},
                Main.Solution.shuffle(new int[]{1, 3, 2, 4}, 2));
    }
}
