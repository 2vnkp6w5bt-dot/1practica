package mirea.lab4;

import java.util.Scanner;

public class INN {

    public static void validateINN(String inn) throws InvalidINNException {
        if (inn == null || !inn.matches("\\d{12}")) {
            throw new InvalidINNException("Недействительный ИНН: '" + inn + "'. ИНН физлица должен состоять ровно из 12 цифр.");
        }

        int[] weights1 = {7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum1 = 0;
        for (int i = 0; i < 10; i++) {
            sum1 += Character.getNumericValue(inn.charAt(i)) * weights1[i];
        }
        int control1 = sum1 % 11;
        if (control1 > 9) control1 = control1 % 10;

        int actualDigit11 = Character.getNumericValue(inn.charAt(10));
        if (control1 != actualDigit11) {
            throw new InvalidINNException("Недействительный ИНН: неверное контрольное число (11-я цифра).");
        }

        int[] weights2 = {3, 7, 2, 4, 10, 3, 5, 9, 4, 6, 8};
        int sum2 = 0;
        for (int i = 0; i < 11; i++) {
            sum2 += Character.getNumericValue(inn.charAt(i)) * weights2[i];
        }
        int control2 = sum2 % 11;
        if (control2 > 9) control2 = control2 % 10;

        int actualDigit12 = Character.getNumericValue(inn.charAt(11));
        if (control2 != actualDigit12) {
            throw new InvalidINNException("Недействительный ИНН: неверное контрольное число (12-я цифра).");
        }

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Оформление заказа");

        System.out.print("Введите ФИО: ");
        String fullName = scanner.nextLine();

        System.out.print("Введите ИНН (12 цифр): ");
        String inn = scanner.nextLine();

        try {
            validateINN(inn);
            System.out.println("\nЗаказ успешно оформлен!");
            System.out.println("Клиент: " + fullName);
            System.out.println("ИНН: " + inn);
        } catch (InvalidINNException e) {
            System.out.println("\nОШИБКА ОФОРМЛЕНИЯ ЗАКАЗА:");
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}