import java.util.*;

class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() { return name; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return name + " - Marks: " + marks;
    }
}

public class StudentStreamExample {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Rohan", 82.5),
            new Student("Sia", 74.0),
            new Student("Aditi", 90.0),
            new Student("Vikram", 68.5),
            new Student("Meera", 78.0)
        );

        System.out.println("Students Scoring Above 75% (Sorted by Marks):");
        
        students.stream()
                .filter(s -> s.getMarks() > 75)                     // filter condition
                .sorted(Comparator.comparingDouble(Student::getMarks).reversed()) // sort by marks descending
                .map(Student::getName)                              // extract only names
                .forEach(System.out::println);                      // display
    }
}
