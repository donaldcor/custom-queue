package com.buo.queue;

import com.buo.queue.Queue.CustomQueue;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomQueueTest {

    @Test
    void testEnqueueDequeue() {
        CustomQueue<String> queue = new CustomQueue<>(3);

        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
    }

    @Test
    void testQueueFull() {
        CustomQueue<Integer> queue = new CustomQueue<>(1);

        queue.enqueue(10);
        assertThrows(IllegalStateException.class, () -> queue.enqueue(20));
    }

    @Test
    void testQueueEmpty() {
        CustomQueue<Integer> queue = new CustomQueue<>(2);
        assertThrows(IllegalStateException.class, queue::dequeue);
    }

    @Test
    void testDequeueWait() throws Exception {
        CustomQueue<String> queue = new CustomQueue<>(2);

        Thread producer = new Thread(() -> {
            try {
                Thread.sleep(200);
                queue.enqueue("X");
            } catch (Exception ignored) {}
        });

        producer.start();
        String value = queue.dequeueWait();

        assertEquals("X", value);
    }
}
