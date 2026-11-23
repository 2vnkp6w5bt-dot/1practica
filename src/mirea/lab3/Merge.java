package mirea.lab3;

public class Merge{

    public static int compare(Student s1, Student s2) {
        return Integer.compare(s1.getAge(), s2.getAge());
    }

    public static void mergeSort(Student[] students) {
        if (students == null || students.length < 2) {
            return;
        }
        mergeSortRecursive(students);
    }

    private static void mergeSortRecursive(Student[] arr) {
        if (arr.length < 2) {
            return;
        }
        int mid = arr.length / 2;
        Student[] left = new Student[mid];
        Student[] right = new Student[arr.length - mid];
        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);
        mergeSortRecursive(left);
        mergeSortRecursive(right);
        merge(arr, left, right);
    }

    private static void merge(Student[] result, Student[] left, Student[] right) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (compare(left[i], right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
    }
//Метод для слияния двух массивов в один
    public static Student[] mergeTwoArrays(Student[] arr1, Student[] arr2) {

        Student[] result = new Student[arr1.length + arr2.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (compare(arr1[i], arr2[j]) <= 0) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }
        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }
        return result;
    }
}
