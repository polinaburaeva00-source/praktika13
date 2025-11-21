package praktika13.tretie;
import java.util.Arrays;

public class MergeSort {

    // Метод для объединения двух отсортированных массивов
    public static Student[] merge(Student[] left, Student[] right) {
        Student[] result = new Student[left.length + right.length];
        int i = 0, j = 0, k = 0;

        // Слияние двух массивов
        while (i < left.length && j < right.length) {
            if (left[i].compareTo(right[j]) <= 0) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        // Копирование оставшихся элементов
        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }

    // Метод сортировки слиянием
    public static Student[] mergeSort(Student[] students) {
        if (students.length <= 1) {
            return students; // Массив уже отсортирован
        }

        int mid = students.length / 2;
        Student[] left = Arrays.copyOfRange(students, 0, mid);
        Student[] right = Arrays.copyOfRange(students, mid, students.length);

        return merge(mergeSort(left), mergeSort(right));
    }
}

