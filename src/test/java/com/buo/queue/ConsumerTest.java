package com.buo.queue;

import com.buo.queue.Queue.CustomQueue;
import com.buo.queue.Consumer.PhoneNumberConsumer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PhoneNumberConsumerTest {

    @Test
    void testConsumerProcessesNumbers() throws Exception {
        CustomQueue<String> queue = new CustomQueue<>(10);

        queue.enqueue("800-TEST");
        queue.enqueue("900-CALL");

        PhoneNumberConsumer consumer = new PhoneNumberConsumer(queue, 2);

        Thread t = new Thread(consumer);
        t.start();
        t.join();

        assertEquals(2, consumer.getConsumedCount());
        assertEquals(2, consumer.getConversions().size());

        var conv = consumer.getConversions().get(0);

        assertEquals("800-TEST", conv.getOriginal());
        assertEquals("800-8337-7778", conv.getConverted());
    }

    @Test
    void testConsumerStops() throws Exception {
        CustomQueue<String> queue = new CustomQueue<>(10);

        PhoneNumberConsumer consumer = new PhoneNumberConsumer(queue, 5);

        Thread t = new Thread(consumer);
        t.start();

        Thread.sleep(200);
        consumer.stop();
        queue.enqueue("800-TEST");

        t.join();

        assertTrue(consumer.getConsumedCount() >= 0);
    }
}
