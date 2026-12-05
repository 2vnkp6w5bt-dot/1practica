package mirea.lab5;

public class Stack {
    private double[] arr;
    private int top;
    private int capacity;

    public Stack(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Размер стека должен быть > 0");
        }
        arr = new double[size];
        capacity = size;
        top = -1;
    }

    public void push(double x) {
        if (isFull()) {
            throw new IllegalStateException("Stack Overflow: стек заполнен");
        }
        top += 1;
        arr[top] = x;
    }

    public double pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        double value = arr[top];
        top -= 1;
        return value;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public void clear() {
        top = -1;
    }

    public void printStack() {
        if (isEmpty()) {
            System.out.println("(стек пуст)");
            return;
        }
        for (int i = 0; i <= top; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}