package com.buo.queue.Consumer;

import com.buo.queue.Queue.CustomQueue;
import com.buo.queue.Converter.PhoneNumberConverter;

import java.util.ArrayList;
import java.util.List;

public class PhoneNumberConsumer implements Runnable {

    private final CustomQueue<String> queue;
    private final int expectedPhones;
    private volatile boolean running = true;
    private int consumedCount = 0;
    private final List<PhoneConversion> conversions = new ArrayList<>();

    public static class PhoneConversion {
        private final String original;
        private final String converted;

        public PhoneConversion(String original, String converted) {
            this.original = original;
            this.converted = converted;
        }

        public String getOriginal() {
            return original;
        }

        public String getConverted() {
            return converted;
        }

        @Override
        public String toString() {
            return original + " -> " + converted;
        }
    }

    public PhoneNumberConsumer(CustomQueue<String> queue, int expectedPhones) {
        this.queue = queue;
        this.expectedPhones = expectedPhones;
    }

    @Override
    public void run() {
        try {
            while (running && consumedCount < expectedPhones) {
                // Esperar hasta que haya elementos en la cola
                String phoneWithText = queue.dequeueWait();

                // Convertir el número telefónico
                String convertedPhone = PhoneNumberConverter.convert(phoneWithText);

                // Registrar la conversión
                PhoneConversion conversion = new PhoneConversion(phoneWithText, convertedPhone);
                synchronized (conversions) {
                    conversions.add(conversion);
                }

                consumedCount++;

                System.out.println("[CONSUMIDOR] Procesado: " + phoneWithText +
                                 " -> " + convertedPhone +
                                 " (Total procesado: " + consumedCount + "/" + expectedPhones + ")");

                // Pequeña pausa para simular tiempo de procesamiento
                Thread.sleep(150);
            }

            System.out.println("[CONSUMIDOR] Finalizado. Total procesado: " + consumedCount + " números.");

        } catch (InterruptedException e) {
            System.out.println("[CONSUMIDOR] Interrumpido.");
            Thread.currentThread().interrupt();
        }
    }

    public void stop() {
        running = false;
    }

    public int getConsumedCount() {
        return consumedCount;
    }

    public List<PhoneConversion> getConversions() {
        synchronized (conversions) {
            return new ArrayList<>(conversions);
        }
    }

    public void printSummary() {
        System.out.println("\n========== RESUMEN DE CONVERSIONES ==========");
        synchronized (conversions) {
            for (int i = 0; i < conversions.size(); i++) {
                PhoneConversion conversion = conversions.get(i);
                System.out.println((i + 1) + ". " + conversion);
            }
        }
        System.out.println("Total de conversiones: " + consumedCount);
        System.out.println("=============================================\n");
    }
}
