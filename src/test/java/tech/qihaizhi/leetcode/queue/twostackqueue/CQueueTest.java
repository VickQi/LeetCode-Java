package tech.qihaizhi.leetcode.queue.twostackqueue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CQueueTest {

    @Test
    @DisplayName("CQueue：用两个栈实现的先进先出队列")
    void plainImplementationShouldBeFifo() {
        CQueue queue = new CQueue();
        assertFifo(queue::appendTail, queue::deleteHead);
    }

    @Test
    @DisplayName("CQueueFlipOnAppendAndDeletion：入队与出队时都翻转")
    void flipOnAppendAndDeletionShouldBeFifo() {
        CQueueFlipOnAppendAndDeletion queue = new CQueueFlipOnAppendAndDeletion();
        assertFifo(queue::appendTail, queue::deleteHead);
    }

    @Test
    @DisplayName("CQueueFlipTwiceOnDeletion：出队时翻转两次")
    void flipTwiceOnDeletionShouldBeFifo() {
        CQueueFlipTwiceOnDeletion queue = new CQueueFlipTwiceOnDeletion();
        assertFifo(queue::appendTail, queue::deleteHead);
    }

    private static void assertFifo(IntConsumer appendTail, IntSupplier deleteHead) {
        assertEquals(-1, deleteHead.getAsInt(), "空队列出队应返回 -1");

        appendTail.accept(1);
        appendTail.accept(2);
        assertEquals(1, deleteHead.getAsInt());

        appendTail.accept(3);
        assertEquals(2, deleteHead.getAsInt());
        assertEquals(3, deleteHead.getAsInt());
        assertEquals(-1, deleteHead.getAsInt(), "队列取空后出队应返回 -1");
    }
}
