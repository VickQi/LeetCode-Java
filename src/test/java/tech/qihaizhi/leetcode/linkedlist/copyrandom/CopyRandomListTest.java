package tech.qihaizhi.leetcode.linkedlist.copyrandom;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tech.qihaizhi.leetcode.common.Node;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class CopyRandomListTest {

    private final Solution solution = new Solution();

    @Test
    @DisplayName("复制带随机指针的链表：结构与 random 指向完全一致且为深拷贝")
    void shouldDeepCopyListWithRandomPointers() {
        Node origin = buildOriginList();
        Node copy = solution.copyRandomList(origin);

        // 节点取值和顺序一致
        assertEquals(7, copy.val);
        assertEquals(13, copy.next.val);
        assertEquals(11, copy.next.next.val);
        assertNull(copy.next.next.next);

        // 所有节点都是新的，不能复用原链表节点
        assertNotSame(origin, copy);
        assertNotSame(origin.next, copy.next);
        assertNotSame(origin.next.next, copy.next.next);

        // random 必须指向新链表中的节点
        assertNull(copy.random);
        assertSame(copy, copy.next.random);
        assertSame(copy.next, copy.next.next.random);
    }

    /**
     * 构造 7 -> 13 -> 11，其中 13.random 指向 7，11.random 指向 13。
     */
    private static Node buildOriginList() {
        Node first = new Node(7);
        Node second = new Node(13);
        Node third = new Node(11);

        first.next = second;
        second.next = third;
        second.random = first;
        third.random = second;

        return first;
    }
}
