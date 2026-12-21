
abstract class Employee {

    final int employeeId;
    String name;

    Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class TeachingStaff extends Employee {

    double basicSalary;
    double allowance;

    TeachingStaff(int id, String name, double basicSalary, double allowance) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {

    double basicSalary;
    double bonus;
    AdministrativeStaff(int id, String name, double basicSalary, double bonus) {
        super(id, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class UniversityEmployeeManagement {

    public static void main(String[] args) {
        TeachingStaff teacher =  new TeachingStaff(101, "Arun", 40000, 10000);
        AdministrativeStaff admin = new AdministrativeStaff(102, "Priya", 30000, 5000);
        System.out.println("=== Teaching Staff Details ===");
        teacher.displayDetails();
        System.out.println("\n=== Administrative Staff Details ===");
        admin.displayDetails();
    }
}
