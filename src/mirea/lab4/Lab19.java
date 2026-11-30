package mirea.lab4;

import java.util.ArrayList;
import java.util.List;

public class Lab19 {
    private List<Student> students;

    public Lab19() {
        students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void sortByGPA() {
        students.sort(new GPAComparator());
    }

    public Student findStudentByName(String name) throws StudentNotFoundException, EmptyStringException {
        if (name == null || name.trim().isEmpty()) {
            throw new EmptyStringException("Ошибка: введена пустая строка. Введите ФИО.");
        }

        for (Student s : students) {
            if (s.getFullName().equals(name.trim())) {
                return s;
            }
        }
        throw new StudentNotFoundException("Студент с ФИО '" + name + "' не найден в базе.");
    }

    public void printAll() {
        if (students.isEmpty()) {
            System.out.println("База студентов пуста.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }
}