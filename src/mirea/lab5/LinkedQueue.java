package mirea.lab5;

/**
 * Очередь на связном списке.
 * Инвариант:
 *   head == null <=> size == 0
 *   tail == null <=> size == 0
 *   если size > 0, head указывает на первый узел, tail — на последний
 *   у tail.next == null
 */
public class LinkedQueue extends AbstractQueue {
    private static class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public LinkedQueue() {
        head = null;
        tail = null;
    }

    /**
     * Предусловие: нет (очередь на списке не имеет фиксированной ёмкости).
     * Постусловие: size увеличился на 1, элемент добавлен в конец.
     */
    @Override
    public void enqueue(int element) {
        Node node = new Node(element);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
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
        return head.value;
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
        int value = head.value;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size = size - 1;
        return value;
    }
}