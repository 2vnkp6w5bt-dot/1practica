package mirea.lab5;

/**
 * Все методы статические и первым аргументом принимают экземпляр.
 * Инвариант тот же, что у ArrayQueue.
 */
public class ArrayQueueADT {
    private int[] items;
    private int capacity;
    private int front;
    private int rear;
    private int size;

    /**
     * Предусловие: capacity > 0.
     * Постусловие: создана пустая очередь.
     */
    public ArrayQueueADT(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость должна быть > 0");
        }
        this.capacity = capacity;
        this.items = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    /**
     * Предусловие: q != null, q.size < q.capacity.
     * Постусловие: q.size увеличился на 1.
     */
    public static void enqueue(ArrayQueueADT q, int element) {
        if (q.size == q.capacity) {
            throw new IllegalStateException("Queue overflow: очередь заполнена");
        }
        q.rear = (q.rear + 1) % q.capacity;
        q.items[q.rear] = element;
        q.size = q.size + 1;
    }

    /**
     * Предусловие: q != null, q.size > 0.
     * Постусловие: возвращён первый элемент, q не изменился.
     */
    public static int element(ArrayQueueADT q) {
        if (q.size == 0) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        return q.items[q.front];
    }

    /**
     * Предусловие: q != null, q.size > 0.
     * Постусловие: возвращён первый элемент, q.size уменьшился на 1.
     */
    public static int dequeue(ArrayQueueADT q) {
        if (q.size == 0) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        int value = q.items[q.front];
        q.front = (q.front + 1) % q.capacity;
        q.size = q.size - 1;
        return value;
    }

    public static int size(ArrayQueueADT q) {
        return q.size;
    }

    public static boolean isEmpty(ArrayQueueADT q) {
        return q.size == 0;
    }

    public static void clear(ArrayQueueADT q) {
        q.front = 0;
        q.rear = -1;
        q.size = 0;
    }
}