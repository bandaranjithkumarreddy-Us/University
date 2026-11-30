public class Student {

    int id;
    String name;
    int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println(id + " " + name + " " + marks);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Ravi", 85);
        Student s2 = new Student(102, "Sai", 95);

        s1.display();
        s2.display();
    }
}