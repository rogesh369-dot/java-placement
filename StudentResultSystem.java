
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("Person constructor called");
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
        System.out.println("Student constructor called");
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
    GraduateStudent(String name, int age, int rollNumber,String department, double cgpa,String thesisTitle) {

        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
        System.out.println("GraduateStudent constructor called");
    }

    String getResult() {
        if (cgpa >= 8.5) {
            return "Distinction";
        } 
        else if (cgpa >= 7) {
            return "First Class";
        } 
        else {
            return "Pass";
        }
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
    }
}

public class StudentResultSystem {
    public static void main(String[] args) {
        System.out.println("\n--- Student 1 ---");
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 23, 101, "Computer Science",
            9.2, "Artificial Intelligence"
        );

        s1.display();
        System.out.println("\n--- Student 2 ---");
        GraduateStudent s2 = new GraduateStudent(
            "Kumar", 24, 102, "Information Technology",
            7.5, "Cloud Computing"
        );

        s2.display();
        System.out.println("\n--- Student 3 ---");
        GraduateStudent s3 = new GraduateStudent(
            "Ravi", 22, 103, "Electronics",
            6.2, "Embedded Systems"
        );
        s3.display();
    }
}
