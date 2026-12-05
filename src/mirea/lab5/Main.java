package mirea.lab5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RPNCalculatorModel model = new RPNCalculatorModel(50);
        Scanner sc = new Scanner(System.in);
        System.out.println("RPN-калькулятор. Пустая строка — выход.");

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                break;
            }
            try {
                double result = model.evaluate(line);
                System.out.println("Результат: " + result);
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}