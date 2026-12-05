package mirea.lab5;

public class Task1Demo {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex zero = factory.createComplex();
        Complex z = factory.createComplex(3, 4);
        Complex neg = factory.createComplex(1, -2);

        System.out.println("Ноль: " + zero);
        System.out.println("Число: " + z);
        System.out.println("Число: " + neg);
    }
}