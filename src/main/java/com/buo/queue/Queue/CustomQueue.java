package com.buo.queue.Queue;

public class CustomQueue<T> {

    private static final int DEFAULT_CAPACITY = 10;
    private final Object[] elements;
    private final int capacity;
    private int front;  // Índice del primer elemento
    private int rear;   // Índice donde se insertará el próximo elemento
    private int size;   // Cantidad actual de elementos

    public CustomQueue() {
        this(DEFAULT_CAPACITY);
    }

    public CustomQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.capacity = capacity;
        this.elements = new Object[capacity];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }


    public synchronized void enqueue(T element) {
        if (element == null) {
            throw new IllegalArgumentException("No se permiten elementos null");
        }
        if (isFull()) {
            throw new IllegalStateException("La cola está llena. Capacidad máxima: " + capacity);
        }

        elements[rear] = element;
        rear = (rear + 1) % capacity;  // Circular array
        size++;

        // Notificar a los threads que están esperando (consumidores)
        notifyAll();
    }

    public synchronized T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }

        @SuppressWarnings("unchecked")
        T element = (T) elements[front];
        elements[front] = null;  // Liberar referencia
        front = (front + 1) % capacity;  // Circular array
        size--;

        // Notificar a los threads que están esperando (productores)
        notifyAll();

        return element;
    }

    public synchronized T dequeueWait() throws InterruptedException {
        while (isEmpty()) {
            wait();  // Esperar hasta que haya elementos
        }
        return dequeue();
    }

    public synchronized T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La cola está vacía");
        }

        @SuppressWarnings("unchecked")
        T element = (T) elements[front];
        return element;
    }

    public synchronized boolean isEmpty() {
        return size == 0;
    }

    public synchronized boolean isFull() {
        return size == capacity;
    }

    public synchronized int size() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    public synchronized void clear() {
        for (int i = 0; i < capacity; i++) {
            elements[i] = null;
        }
        front = 0;
        rear = 0;
        size = 0;

        // Notificar a todos los threads esperando
        notifyAll();
    }

    @Override
    public synchronized String toString() {
        if (isEmpty()) {
            return "CustomQueue[]";
        }

        StringBuilder sb = new StringBuilder("CustomQueue[");
        int index = front;
        for (int i = 0; i < size; i++) {
            sb.append(elements[index]);
            if (i < size - 1) {
                sb.append(", ");
            }
            index = (index + 1) % capacity;
        }
        sb.append("]");
        return sb.toString();
    }
}
