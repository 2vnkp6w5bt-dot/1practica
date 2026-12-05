package mirea.lab5;

public class RPNCalculatorModel {
    private Stack stack;

    public RPNCalculatorModel(int stackSize) {
        stack = new Stack(stackSize);
    }

    public double evaluate(String expression) {
        stack.clear();

        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalStateException("Пустое выражение");
        }

        String[] tokens = expression.trim().split("\\s+");

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];

            if (isNumber(token)) {
                stack.push(Double.parseDouble(token));
            } else if (isOperator(token)) {
                applyOperator(token);
            } else {
                throw new IllegalStateException("Неизвестный токен: " + token);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalStateException(
                    "Некорректное выражение: в стеке " + stack.size()
                            + " элементов, ожидался 1"
            );
        }

        return stack.pop();
    }

    private void applyOperator(String op) {
        if (stack.size() < 2) {
            throw new IllegalStateException(
                    "Невозможно выполнить POP для пустого стека (операция '" + op + "')"
            );
        }

        double b = stack.pop();
        double a = stack.pop();
        double result;

        if (op.equals("+")) {
            result = a + b;
        } else if (op.equals("-")) {
            result = a - b;
        } else if (op.equals("*")) {
            result = a * b;
        } else if (op.equals("/")) {
            if (b == 0) {
                throw new ArithmeticException("деление на ноль");
            }
            result = a / b;
        } else {
            throw new IllegalArgumentException("Неизвестная операция: " + op);
        }

        stack.push(result);
    }

    private boolean isNumber(String t) {
        try {
            Double.parseDouble(t);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String t) {
        return t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/");
    }
}