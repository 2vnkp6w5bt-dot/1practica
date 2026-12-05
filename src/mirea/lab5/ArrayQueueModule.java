package mirea.lab5;

/**
 * Очередь как модуль: один экземпляр на статических переменных класса.
 * Инвариант тот же, что у ArrayQueue.
 */
public class ArrayQueueModule {
    private static int[] items = new int[10];
    private static int capacity = 10;
    private static int front = 0;
    private static int rear = -1;
    private static int size = 0;

    /**
     * Предусловие: size < capacity.
     * Постусловие: size увеличился на 1.
     */
    public static void enqueue(int element) {
        if (size == capacity) {
            throw new IllegalStateException("Queue overflow: очередь заполнена");
        }
        rear = (rear + 1) % capacity;
        items[rear] = element;
        size = size + 1;
    }

    /**
     * Предусловие: size > 0.
     * Постусловие: возвращён первый элемент, очередь не изменилась.
     */
    public static int element() {
        if (size == 0) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        return items[front];
    }

    /**
     * Предусловие: size > 0.
     * Постусловие: возвращён первый элемент, size уменьшился на 1.
     */
    public static int dequeue() {
        if (size == 0) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        int value = items[front];
        front = (front + 1) % capacity;
        size = size - 1;
        return value;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }
}