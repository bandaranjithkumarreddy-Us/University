public class Student {

    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Ravi");
        Student s2 = new Student(102, "Sai");

        s1.display();
        s2.display();
    }
}
