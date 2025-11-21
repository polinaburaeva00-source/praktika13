package praktika13.vtoroe;


public class TestSorting {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 3.5),
                new Student("Bob", 4.0),
                new Student("Charlie", 3.0),
                new Student("David", 3.8)
        };

        System.out.println("Before sorting:");
        for (Student student : students) {
            System.out.println(student);
        }

        SortingStudentsByGPA comparator = new SortingStudentsByGPA();
        QuickSort.quickSort(students, comparator);

        System.out.println("\nAfter sorting by GPA:");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}

