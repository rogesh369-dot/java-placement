
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int rollNumber;
    String department;
    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesisTitle;
    GraduateStudent(String name, int age, int rollNumber, String department, double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } else if (cgpa >= 7.0) {
            return "First Class";
        } else {
            return "Pass";
        }
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
        System.out.println("--------------------------");
    }
}

public class StudentResultSystemm {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 23, 101, "Computer Science",
            9.2, "Artificial Intelligence"
        );
        GraduateStudent s2 = new GraduateStudent(
            "Bala", 24, 102, "Information Technology",
            7.5, "Cloud Computing"
        );
        GraduateStudent s3 = new GraduateStudent(
            "Kumar", 22, 103, "Electronics",
            6.2, "IoT Applications"
        );
        System.out.println("STUDENT RESULT DETAILS");
        System.out.println("==========================");
        s1.display();
        s2.display();
        s3.display();
    }
}
