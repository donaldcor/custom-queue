package com.buo.queue;

import com.buo.queue.Queue.CustomQueue;
import com.buo.queue.Producer.PhoneNumberProducer;
import com.buo.queue.Consumer.PhoneNumberConsumer;

public class PhoneQueueApplication {

    public static void main(String[] args) {
        final int numberOfPhones = 20;

        // Crear la cola con capacidad de 10 elementos
        CustomQueue<String> queue = new CustomQueue<>(10);

        // Crear productor y consumidor
        PhoneNumberProducer producer = new PhoneNumberProducer(queue, numberOfPhones);
        PhoneNumberConsumer consumer = new PhoneNumberConsumer(queue, numberOfPhones);

        // Crear threads
        Thread producerThread = new Thread(producer, "Producer-Thread");
        Thread consumerThread = new Thread(consumer, "Consumer-Thread");

        System.out.println("Iniciando procesamiento de " + numberOfPhones + " números telefónicos...\n");

        // Iniciar ambos threads
        producerThread.start();
        consumerThread.start();

        // Esperar a que ambos threads terminen
        try {
            producerThread.join();
            consumerThread.join();

            System.out.println("\n=== PROCESAMIENTO COMPLETADO ===");

            // Mostrar resumen de conversiones
            consumer.printSummary();

            // Mostrar estadísticas finales
            System.out.println("Estadísticas finales:");
            System.out.println("- Números producidos: " + producer.getProducedCount());
            System.out.println("- Números consumidos: " + consumer.getConsumedCount());
            System.out.println("- Cola final (tamaño): " + queue.size());
            System.out.println("- Cola vacía: " + queue.isEmpty());

        } catch (InterruptedException e) {
            System.err.println("Error: El proceso fue interrumpido.");
            e.printStackTrace();
        }
    }
}
