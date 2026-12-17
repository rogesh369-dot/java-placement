
class Student {

    int studentId;
    String name;
    static int totalStudents = 0;

    Student(int id, String n) {
        studentId = id;
        name = n;
        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

public class University {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Ravi");
        System.out.println("University Student Details");
        System.out.println("---------------------------");
        s1.display();
        s2.display();
        s3.display();
        s4.display();
        Student.displayTotal();
    }
}
