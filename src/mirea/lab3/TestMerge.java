package mirea.lab3;

public class TestMerge {
    public static void main(String[] args) {

        Student[] group1 = {
                new Student("Иван", 20),
                new Student("Анна", 18),
                new Student("Петр", 22)
        };

        Student[] group2 = {
                new Student("Маша", 19),
                new Student("Олег", 25),
                new Student("Дима", 17),
                new Student("Света", 21)
        };

        Merge.mergeSort(group1);
        Merge.mergeSort(group2);

        Student[] merged = Merge.mergeTwoArrays(group1, group2);

        System.out.println("\nОбъединенный список");
        for (Student s : merged) System.out.println(s);
    }
}