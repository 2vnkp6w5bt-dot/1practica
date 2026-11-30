package mirea.lab4;

public class Main {
    public static void main(String[] args) {

        GenericClass<String, Animal, Integer> obj =
                new GenericClass<>("Текст", new Animal("Собака"), 123);

        System.out.println("T = " + obj.getT());
        System.out.println("V = " + obj.getV());
        System.out.println("K = " + obj.getK());

        System.out.println("\nИмена классов:");
        obj.printClassNames();

        Integer[] nums = {5, 1, 9, 3};
        MinMax<Integer> minMax = new MinMax<>(nums);
        System.out.println("\nМинимум: " + minMax.getMin());
        System.out.println("Максимум: " + minMax.getMax());

        int a = 10;
        double b = 2.5;
        System.out.println("\nСложение: " + Calculator.sum(a, b));
        System.out.println("Умножение: " + Calculator.multiply(a, b));
        System.out.println("Деление: " + Calculator.divide(a, b));
        System.out.println("Вычитание: " + Calculator.subtraction(a, b));
    }
}