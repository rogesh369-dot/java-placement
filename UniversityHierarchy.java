
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution object is created");
    }

    void display() {
        System.out.println("Institution Name: " + name);
        System.out.println("Location: " + location);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Institution object is destroyed");
        super.finalize();
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;
    College(String name, String location,String affiliatedUniversity, int numberOfDepartments) {
        super(name, location);
        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;
        System.out.println("College object is created");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Affiliated University: " + affiliatedUniversity);
        System.out.println("Number of Departments: " + numberOfDepartments);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("College object is destroyed");
        super.finalize();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location, String affiliatedUniversity, int numberOfDepartments, String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);
        this.deptName = deptName;
        this.hod = hod;
        System.out.println("Department object is created");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Department object is destroyed");
        super.finalize();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {
        System.out.println("Creating Department Object");
        Department d1 = new Department(
            "ABC Institution",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Kumar"
        );

        System.out.println("\n--- Department Details ---");
        d1.display();
        d1 = null;
        System.gc();
        System.out.println("\nEnd of Main Method");
    }
}
