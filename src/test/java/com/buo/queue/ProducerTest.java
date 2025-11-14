package com.buo.queue;

import com.buo.queue.Queue.CustomQueue;
import com.buo.queue.Producer.PhoneNumberProducer;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class PhoneNumberProducerTest {

    @Test
    void testProducerAddsToQueue() throws InterruptedException {
        CustomQueue<String> queue = new CustomQueue<>(20);

        List<String> phones = List.of("800-TEST", "900-CALL", "888-HELP");

        PhoneNumberProducer producer = new PhoneNumberProducer(queue, phones);

        Thread t = new Thread(producer);
        t.start();
        t.join();

        assertEquals(3, producer.getProducedCount());
        assertEquals(3, queue.size());
    }

    @Test
    void testProducerStops() throws Exception {
        CustomQueue<String> queue = new CustomQueue<>(10);

        PhoneNumberProducer producer = new PhoneNumberProducer(queue, 50);

        Thread t = new Thread(producer);
        t.start();

        Thread.sleep(300);
        producer.stop();
        t.join();

        assertTrue(producer.getProducedCount() > 0);
    }
}
