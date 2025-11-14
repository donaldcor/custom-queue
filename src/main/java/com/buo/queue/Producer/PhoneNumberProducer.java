package com.buo.queue.Producer;

import com.buo.queue.Queue.CustomQueue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class PhoneNumberProducer implements Runnable {

    private final CustomQueue<String> queue;
    private final int numberOfPhones;
    private final List<String> phoneNumbers;
    private volatile boolean running = true;
    private int producedCount = 0;

    private static final List<String> SAMPLE_PHONES = Arrays.asList(
            "800-TEST",
            "888-HELP",
            "900-CALL",
            "800-FLOWERS",
            "888-PIZZA",
            "800-CONTACT",
            "877-CASH",
            "866-SUPPORT",
            "800-DOCTORS",
            "888-LAWYER",
            "800-REPAIR",
            "877-TRAVEL",
            "866-HOTELS",
            "800-MOVIES",
            "888-BOOKS",
            "800-MUSIC",
            "877-GAMES",
            "866-SPORTS",
            "800-NEWS",
            "888-WEATHER"
    );

    public PhoneNumberProducer(CustomQueue<String> queue, int numberOfPhones) {
        this.queue = queue;
        this.numberOfPhones = numberOfPhones;
        this.phoneNumbers = generatePhoneNumbers(numberOfPhones);
    }

    public PhoneNumberProducer(CustomQueue<String> queue, List<String> phoneNumbers) {
        this.queue = queue;
        this.numberOfPhones = phoneNumbers.size();
        this.phoneNumbers = new ArrayList<>(phoneNumbers);
    }

    private List<String> generatePhoneNumbers(int count) {
        List<String> phones = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            phones.add(SAMPLE_PHONES.get(random.nextInt(SAMPLE_PHONES.size())));
        }

        return phones;
    }

    @Override
    public void run() {
        try {
            for (String phone : phoneNumbers) {
                if (!running) {
                    break;
                }

                // Intentar agregar a la cola
                boolean added = false;
                while (!added && running) {
                    try {
                        queue.enqueue(phone);
                        producedCount++;
                        System.out.println("[PRODUCTOR] Agregado a la cola: " + phone +
                                         " (Total producido: " + producedCount + "/" + numberOfPhones + ")");
                        added = true;

                        // Pequeña pausa para simular tiempo de producción
                        Thread.sleep(100);

                    } catch (IllegalStateException e) {
                        // Cola llena, esperar un poco
                        System.out.println("[PRODUCTOR] Cola llena, esperando...");
                        Thread.sleep(200);
                    }
                }
            }

            System.out.println("[PRODUCTOR] Finalizado. Total producido: " + producedCount + " números.");

        } catch (InterruptedException e) {
            System.out.println("[PRODUCTOR] Interrumpido.");
            Thread.currentThread().interrupt();
        }
    }

    public void stop() {
        running = false;
    }

    public int getProducedCount() {
        return producedCount;
    }

    public List<String> getPhoneNumbers() {
        return new ArrayList<>(phoneNumbers);
    }
}
