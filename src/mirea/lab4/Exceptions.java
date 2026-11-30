package mirea.lab4;

import java.util.Scanner;

public class Exceptions {

    public static void main(String[] args) {
        System.out.println("Задание 1");
        exceptionDemoStep3();

        System.out.println("\nЗадание 2, 3, 4 (Ввод с клавиатуры)");
        exceptionDemoCombined();
    }

    public static void exceptionDemoStep3() {
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Нельзя делить на ноль");
        }
    }

    public static void exceptionDemoCombined() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        }
        catch (Exception e) {
            System.out.println("Перехвачено исключение: " + e.getClass().getSimpleName());
        }
        finally {
            System.out.println("Работа программы завершена.");
            myScanner.close();
        }
    }
}