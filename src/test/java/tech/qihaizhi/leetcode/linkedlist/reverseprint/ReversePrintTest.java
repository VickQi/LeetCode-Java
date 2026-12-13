package tech.qihaizhi.leetcode.linkedlist.reverseprint;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tech.qihaizhi.leetcode.common.ListNode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ReversePrintTest {

    @Test
    @DisplayName("StackSolution：借助栈从尾到头打印链表")
    void stackImplementation() {
        StackSolution solution = new StackSolution();
        assertArrayEquals(new int[]{2, 3, 1}, solution.reversePrint(buildList(1, 3, 2)));
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, solution.reversePrint(buildList(1, 2, 3, 4, 5)));
        assertArrayEquals(new int[0], solution.reversePrint(null));
    }

    @Test
    @DisplayName("ReverseLinkedListSolution：反转链表后依次取值")
    void reverseLinkedListImplementation() {
        ReverseLinkedListSolution solution = new ReverseLinkedListSolution();
        assertArrayEquals(new int[]{2, 3, 1}, solution.reversePrint(buildList(1, 3, 2)));
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, solution.reversePrint(buildList(1, 2, 3, 4, 5)));
        assertArrayEquals(new int[0], solution.reversePrint(null));
    }

    private static ListNode buildList(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }
        return dummy.next;
    }
}
