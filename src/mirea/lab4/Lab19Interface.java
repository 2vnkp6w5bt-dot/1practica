package mirea.lab4;

import java.util.Scanner;

public class Lab19Interface {
    private Lab19 lab19;
    private Scanner scanner;

    public Lab19Interface() {
        lab19 = new Lab19();
        scanner = new Scanner(System.in);
    }

    public void start() {
        lab19.addStudent(new Student("Иван Иванов", 4.2));
        lab19.addStudent(new Student("Анна Петрова", 4.8));
        lab19.addStudent(new Student("Петр Сидоров", 3.5));

        while (true) {
            System.out.println("\nМЕНЮ");
            System.out.println("1. Показать всех студентов");
            System.out.println("2. Отсортировать по среднему баллу");
            System.out.println("3. Найти студента по ФИО");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    lab19.printAll();
                    break;
                case "2":
                    lab19.sortByGPA();
                    System.out.println("Сортировка выполнена!");
                    lab19.printAll();
                    break;
                case "3":
                    System.out.print("Введите ФИО для поиска: ");
                    String searchName = scanner.nextLine();
                    try {
                        Student found = lab19.findStudentByName(searchName);
                        System.out.println("Найден: " + found);
                    } catch (EmptyStringException e) {
                        System.out.println("Ошибка ввода: " + e.getMessage());
                    } catch (StudentNotFoundException e) {
                        System.out.println("Ошибка поиска: " + e.getMessage());
                    }
                    break;
                case "0":
                    System.out.println("Выход из программы.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверная команда. Попробуйте снова.");
            }
        }
    }
}