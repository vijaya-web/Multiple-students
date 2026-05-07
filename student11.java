import java.util.ArrayList;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("----------------");
    }

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Rahul"));
        students.add(new Student(2, "Priya"));
        students.add(new Student(3, "Kiran"));

        for (Student s : students) {
            s.display();
        }
    }
}