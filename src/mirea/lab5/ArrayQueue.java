package mirea.lab5;

/**
 * Циклическая очередь на массиве.
 * Инвариант:
 *   0 <= size <= capacity
 *   front — индекс первого элемента (если size > 0)
 *   rear  — индекс последнего элемента (если size > 0)
 *   при size == 0 front и rear не имеют смысла
 *   элементы хранятся по кругу: следующий индекс после capacity-1 равен 0
 */
public class ArrayQueue implements Queue {
    private int[] items;
    private int capacity;
    private int front;
    private int rear;
    private int size;

    /**
     * Предусловие: capacity > 0.
     * Постусловие: очередь пуста (size == 0).
     */
    public ArrayQueue(int capacity) {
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
     * Предусловие: !isFull(), т.е. size < capacity.
     * Постусловие: size увеличился на 1, элемент добавлен в конец.
     */
    @Override
    public void enqueue(int element) {
        if (size == capacity) {
            throw new IllegalStateException("Queue overflow: очередь заполнена");
        }
        rear = (rear + 1) % capacity;
        items[rear] = element;
        size = size + 1;
    }

    /**
     * Предусловие: !isEmpty().
     * Постусловие: возвращён первый элемент, очередь не изменилась.
     */
    @Override
    public int element() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        return items[front];
    }

    /**
     * Предусловие: !isEmpty().
     * Постусловие: возвращён первый элемент, size уменьшился на 1.
     */
    @Override
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue underflow: очередь пуста");
        }
        int value = items[front];
        front = (front + 1) % capacity;
        size = size - 1;
        return value;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        front = 0;
        rear = -1;
        size = 0;
    }
}