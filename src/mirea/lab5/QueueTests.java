package mirea.lab5;

public class QueueTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            System.out.println("[OK]   " + name);
            passed = passed + 1;
        } else {
            System.out.println("[FAIL] " + name);
            failed = failed + 1;
        }
    }

    private static void checkEquals(String name, int expected, int actual) {
        check(name + " (ожидалось " + expected + ", получено " + actual + ")",
                expected == actual);
    }

    private static void testArrayQueue() {
        System.out.println("Тесты ArrayQueue");

        ArrayQueue q = new ArrayQueue(3);
        check("новая очередь пуста", q.isEmpty());
        checkEquals("size = 0", 0, q.size());

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        checkEquals("size = 3", 3, q.size());
        checkEquals("element = 1", 1, q.element());
        checkEquals("dequeue = 1", 1, q.dequeue());
        checkEquals("dequeue = 2", 2, q.dequeue());
        checkEquals("size = 1", 1, q.size());

        q.enqueue(4);
        checkEquals("element = 3", 3, q.element());
        checkEquals("dequeue = 3", 3, q.dequeue());
        checkEquals("dequeue = 4", 4, q.dequeue());
        check("очередь пуста", q.isEmpty());

        try {
            q.dequeue();
            check("dequeue из пустой должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("dequeue из пустой, " + e.getMessage(),
                    e.getMessage().contains("underflow"));
        }

        try {
            ArrayQueue full = new ArrayQueue(1);
            full.enqueue(1);
            full.enqueue(2);
            check("enqueue в полную должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("enqueue в полную, " + e.getMessage(),
                    e.getMessage().contains("overflow"));
        }

        ArrayQueue q2 = new ArrayQueue(3);
        q2.enqueue(1);
        q2.enqueue(2);
        q2.clear();
        check("после clear пусто", q2.isEmpty());
        checkEquals("после clear size = 0", 0, q2.size());
    }

    private static void testArrayQueueADT() {
        System.out.println();
        System.out.println("Тесты ArrayQueueADT");

        ArrayQueueADT q = new ArrayQueueADT(3);
        check("новая очередь пуста", ArrayQueueADT.isEmpty(q));

        ArrayQueueADT.enqueue(q, 10);
        ArrayQueueADT.enqueue(q, 20);
        ArrayQueueADT.enqueue(q, 30);
        checkEquals("size = 3", 3, ArrayQueueADT.size(q));
        checkEquals("element = 10", 10, ArrayQueueADT.element(q));
        checkEquals("dequeue = 10", 10, ArrayQueueADT.dequeue(q));
        checkEquals("dequeue = 20", 20, ArrayQueueADT.dequeue(q));
        checkEquals("dequeue = 30", 30, ArrayQueueADT.dequeue(q));
        check("очередь пуста", ArrayQueueADT.isEmpty(q));

        try {
            ArrayQueueADT.dequeue(q);
            check("dequeue из пустой должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("dequeue из пустой, " + e.getMessage(),
                    e.getMessage().contains("underflow"));
        }
    }

    private static void testArrayQueueModule() {
        System.out.println();
        System.out.println("Тесты ArrayQueueModule");

        ArrayQueueModule.clear();
        check("после clear пусто", ArrayQueueModule.isEmpty());

        ArrayQueueModule.enqueue(5);
        ArrayQueueModule.enqueue(6);
        ArrayQueueModule.enqueue(7);
        checkEquals("size = 3", 3, ArrayQueueModule.size());
        checkEquals("element = 5", 5, ArrayQueueModule.element());
        checkEquals("dequeue = 5", 5, ArrayQueueModule.dequeue());
        checkEquals("dequeue = 6", 6, ArrayQueueModule.dequeue());
        checkEquals("dequeue = 7", 7, ArrayQueueModule.dequeue());
        check("очередь пуста", ArrayQueueModule.isEmpty());

        ArrayQueueModule.clear();
    }

    private static void testLinkedQueue() {
        System.out.println();
        System.out.println("Тесты LinkedQueue");

        LinkedQueue q = new LinkedQueue();
        check("новая очередь пуста", q.isEmpty());

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        checkEquals("size = 3", 3, q.size());
        checkEquals("element = 1", 1, q.element());
        checkEquals("dequeue = 1", 1, q.dequeue());
        checkEquals("dequeue = 2", 2, q.dequeue());
        checkEquals("dequeue = 3", 3, q.dequeue());
        check("очередь пуста", q.isEmpty());

        try {
            q.dequeue();
            check("dequeue из пустой должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("dequeue из пустой, " + e.getMessage(),
                    e.getMessage().contains("underflow"));
        }

        q.enqueue(7);
        q.enqueue(8);
        q.clear();
        check("после clear пусто", q.isEmpty());
        checkEquals("после clear size = 0", 0, q.size());
    }

    public static void main(String[] args) {
        testArrayQueue();
        testArrayQueueADT();
        testArrayQueueModule();
        testLinkedQueue();

        System.out.println();
        System.out.println("Итого: passed=" + passed + ", failed=" + failed);
    }
}