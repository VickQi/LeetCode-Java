package tech.qihaizhi.leetcode.stack.minstack;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MinStackTest {

    @Test
    @DisplayName("MinStack：返回栈中最小元素")
    void stackBasedImplementation() {
        MinStack stack = new MinStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        assertEquals(-3, stack.min());

        stack.pop();
        assertEquals(0, stack.top());
        assertEquals(-2, stack.min());
    }

    @Test
    @DisplayName("MinStack：重复最小值被正确弹出")
    void stackBasedImplementationWithDuplicatedMinimum() {
        MinStack stack = new MinStack();
        stack.push(0);
        stack.push(1);
        stack.push(0);
        assertEquals(0, stack.min());

        stack.pop();
        assertEquals(0, stack.min());
    }

    @Test
    @DisplayName("MinStackWithOrderedSupportStack：与 MinStack 行为一致")
    void arrayBasedImplementation() {
        MinStackWithOrderedSupportStack stack = new MinStackWithOrderedSupportStack();
        stack.push(-2);
        stack.push(0);
        stack.push(-3);
        assertEquals(-3, stack.min());

        stack.pop();
        assertEquals(0, stack.top());
        assertEquals(-2, stack.min());
    }
}
