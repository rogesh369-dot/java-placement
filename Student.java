public class Student {

    int rollNo;
    String name, course, email;
    double fees;
    static int nextEmail = 1;

    Student(int rollNo, String name) {
        this(rollNo, name, "General", 50000.0, null);
    }

    Student(int rollNo, String name, String course) {
        this(rollNo, name, course, 50000.0, null);
    }

    Student(int rollNo, String name, String course, double fees) {
        this(rollNo, name, course, fees, null);
    }

    Student(int rollNo, String name, String course, double fees, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.fees = fees;
        this.email = (email == null) ? "student" + nextEmail++ + "@college.edu" : email;

    }

    Student(Student other) {
        this(other.rollNo, other.name, other.course, other.fees, other.email);
    }

    void display() {
        System.out.println(rollNo + " | " + name + " | " + course + " | " + fees + " | " + email);

    }

    public static void main(String[] args) {
        Student s1 = new Student(1, "Arun");
        Student s2 = new Student(2, "Banu", "Java");
        Student s3 = new Student(3, "Charan", "MERN", 60000);
        Student s4 = new Student(4, "Divya", "Python", 55000, "divya@mail.com");
        Student s5 = new Student(s2);
        s1.display(); s2.display(); s3.display(); s4.display(); s5.display();
        s5.name = "Copied Banu";
        System.out.println("Original:"); s2.display();
        System.out.println("Copy:"); s5.display();

    }

}