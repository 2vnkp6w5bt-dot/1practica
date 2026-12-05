package mirea.lab5;

public class CalculatorTests {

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

    private static void checkEquals(String name, double expected, double actual, double delta) {
        boolean ok = Math.abs(expected - actual) <= delta;
        check(name + " (ожидалось " + expected + ", получено " + actual + ")", ok);
    }

    private static void testStack() {
        System.out.println("Тесты стека");

        try {
            Stack s = new Stack(2);
            s.push(1);
            s.push(2);
            s.push(3);
            check("push в полный стек должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("push в полный стек, " + e.getMessage(),
                    e.getMessage().contains("Stack Overflow"));
        }

        try {
            Stack s = new Stack(2);
            s.pop();
            check("pop из пустого стека должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("pop из пустого стека, " + e.getMessage(),
                    e.getMessage().contains("POP для пустого стека"));
        }

        try {
            new Stack(0);
            check("new Stack(0) должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("new Stack(0), " + e.getMessage(),
                    e.getMessage().contains("Размер стека должен быть > 0"));
        }

        Stack s = new Stack(3);
        s.push(10);
        s.push(20);
        s.push(30);
        checkEquals("pop возвращает 30", 30, s.pop(), 1e-9);
        checkEquals("pop возвращает 20", 20, s.pop(), 1e-9);
        check("size = 1", s.size() == 1);
        s.pop();
        check("стек пуст", s.isEmpty());
    }

    private static void testCalculator() {
        System.out.println();
        System.out.println("Тесты калькулятора");

        RPNCalculatorModel model = new RPNCalculatorModel(50);

        checkEquals("2 3 +", 5, model.evaluate("2 3 +"), 1e-9);
        checkEquals("2 3 * 4 5 * +", 26, model.evaluate("2 3 * 4 5 * +"), 1e-9);
        checkEquals("2 3 4 5 6 * + - /", -0.064516129,
                model.evaluate("2 3 4 5 6 * + - /"), 1e-6);
        checkEquals("2 3 + 4 *", 20, model.evaluate("2 3 + 4 *"), 1e-9);
        checkEquals("1.5 2.5 +", 4, model.evaluate("1.5 2.5 +"), 1e-9);
        checkEquals("2 3 - (должно быть -1)", -1, model.evaluate("2 3 -"), 1e-9);
        checkEquals("6 3 / (должно быть 2)", 2, model.evaluate("6 3 /"), 1e-9);

        try {
            model.evaluate("1 2 + *");
            check("1 2 + * должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("1 2 + *, " + e.getMessage(),
                    e.getMessage().contains("POP для пустого стека"));
        }

        try {
            model.evaluate("1 2");
            check("1 2 должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("1 2, " + e.getMessage(),
                    e.getMessage().contains("ожидался 1"));
        }

        try {
            model.evaluate("5 0 /");
            check("5 0 / должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("5 0 /, " + e.getMessage(),
                    e.getMessage().contains("деление на ноль"));
        }

        try {
            model.evaluate("   ");
            check("пустое выражение должно бросить исключение", false);
        } catch (RuntimeException e) {
            check("пустое выражение, " + e.getMessage(),
                    e.getMessage().contains("Пустое выражение"));
        }

        try {
            model.evaluate("2 3 ^");
            check("2 3 ^ должен бросить исключение", false);
        } catch (RuntimeException e) {
            check("2 3 ^, " + e.getMessage(),
                    e.getMessage().contains("Неизвестный токен"));
        }
    }

    public static void main(String[] args) {
        testStack();
        testCalculator();

        System.out.println();
        System.out.println("Итого: passed=" + passed + ", failed=" + failed);
    }
}