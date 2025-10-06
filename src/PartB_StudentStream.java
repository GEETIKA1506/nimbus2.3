import java.util.*;
import java.util.stream.*;

public class PartB_StudentStream {

    static class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return name + " (" + grade + ")";
        }
    }

    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("John", 85),
                new Student("Mary", 92),
                new Student("Steve", 78)
        );

        System.out.println("Students with grade > 80, sorted descending:");
        students.stream()
                .filter(s -> s.grade > 80)
                .sorted((s1, s2) -> Double.compare(s2.grade, s1.grade))
                .forEach(System.out::println);
    }
}
