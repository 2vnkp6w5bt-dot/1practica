package mirea.lab4;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Lab21 {

    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T element : array) {
            list.add(element);
        }
        return list;
    }

    public static class GenericArrayHolder<T> {
        private T[] array;

        public GenericArrayHolder(T[] array) {
            this.array = array;
        }

        public T getElement(int index) {
            if (index < 0 || index >= array.length) {
                throw new IndexOutOfBoundsException("Неверный индекс: " + index);
            }
            return array[index];
        }

        public void printArray() {
            System.out.println(Arrays.toString(array));
        }
    }

    public static void printFirstFiveFromDirectory(String path) {
        File dir = new File(path);
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Указанный путь не является директорией или не существует.");
            return;
        }

        File[] files = dir.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("Папка пуста.");
            return;
        }

        List<File> fileList = arrayToList(files);

        System.out.println("Первые 5 элементов каталога " + path + ":");
        int count = Math.min(5, fileList.size());
        for (int i = 0; i < count; i++) {
            System.out.println(fileList.get(i).getName());
        }
    }

    public static void main(String[] args) {

        Integer[] intArray = {1, 2, 3, 4, 5};
        List<Integer> intList = arrayToList(intArray);
        System.out.println("Список из чисел: " + intList);

        String[] strArray = {"Java", "is", "cool"};
        List<String> strList = arrayToList(strArray);
        System.out.println("Список из строк: " + strList);

        GenericArrayHolder<Double> doubleHolder = new GenericArrayHolder<>(new Double[]{1.1, 2.2, 3.3});
        System.out.print("Массив: ");
        doubleHolder.printArray();
        System.out.println("Элемент с индексом 1: " + doubleHolder.getElement(1));

        String testPath = "C:\\Users\\Lena\\Documents\\Маша\\Java\\project1";
        printFirstFiveFromDirectory(testPath);
    }
}