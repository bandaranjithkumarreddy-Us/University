import java.util.ArrayList;
import java.util.List;

class Student {
    private final int id;
    private final String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Student firstStudent = new Student(101, "Ranjith");
        students.add(firstStudent);

        students.add(new Student(102, "Sai"));
        students.add(new Student(103, "Vijay"));
        students.add(new Student(104, "Ranjith"));
        students.add(new Student(105, "Raj"));

        for (Student student : students) {
            System.out.println(student);
        }
    }
}