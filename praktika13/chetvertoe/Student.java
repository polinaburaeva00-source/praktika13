package praktika13.chetvertoe;

public class Student implements Comparable<Student> {
    private String name;
    private double GPA;

    public Student(String name, double GPA) {
        this.name = name;
        this.GPA = GPA;
    }

    public double getGPA() {
        return GPA;
    }

    public String getName() {
        return name;
    }

    // Реализация метода compareTo для сортировки по GPA
    @Override
    public int compareTo(Student other) {
        return Double.compare(this.GPA, other.GPA); // Сортировка по возрастанию GPA
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", GPA=" + GPA +
                '}';
    }
}

