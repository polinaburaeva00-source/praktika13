package praktika13.tretie;

public class TestMergeSort {
    public static void main(String[] args) {
        Student[] students1 = {
                new Student("Alice", 3.5),
                new Student("Bob", 4.0)
        };

        Student[] students2 = {
                new Student("Charlie", 3.0),
                new Student("David", 3.8)
        };

        // Объединение двух списков
        Student[] mergedStudents = new Student[students1.length + students2.length];
        System.arraycopy(students1, 0, mergedStudents, 0, students1.length);
        System.arraycopy(students2, 0, mergedStudents, students1.length, students2.length);

        System.out.println("Before sorting:");
        for (Student student : mergedStudents) {
            System.out.println(student);
        }

        // Сортировка объединенного списка
        Student[] sortedStudents = MergeSort.mergeSort(mergedStudents);

        System.out.println("\nAfter sorting by name:");
        for (Student student : sortedStudents) {
            System.out.println(student);
        }
    }
}

