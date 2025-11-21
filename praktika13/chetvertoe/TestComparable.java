package praktika13.chetvertoe;

import java.util.Arrays;

public class TestComparable {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 3.5),
                new Student("Bob", 4.0),
                new Student("Charlie", 3.2),
                new Student("David", 3.8)
        };

        System.out.println("Before sorting:");
        for (Student student : students) {
            System.out.println(student);
        }

        // Сортировка массива студентов
        Arrays.sort(students);

        System.out.println("\nAfter sorting by GPA:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}

