package mirea.lab4;

public class Student {
    private String fullName;
    private double gpa;

    public Student(String fullName, double gpa) {
        this.fullName = fullName;
        this.gpa = gpa;
    }

    public String getFullName() {
        return fullName;
    }

    public double getGpa() {
        return gpa;
    }

    @Override
    public String toString() {
        return "Студент: " + fullName + " | GPA: " + String.format("%.2f", gpa);
    }
}