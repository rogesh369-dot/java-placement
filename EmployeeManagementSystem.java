
class Employee {
    int empId;
    String empName;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    protected double calculateSalary() {
        return 0;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20)
                + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Employee e;
        PermanentEmployee p = new PermanentEmployee(101, "Arun", 30000);
        ContractEmployee c = new ContractEmployee(102, "Bala", 20, 800);
        Intern i = new Intern(103, "Kumar");
        System.out.println("PERMANENT EMPLOYEE");
        e = p;
        e.display();
        System.out.println("Salary: Rs." + e.calculateSalary());
        System.out.println();
        System.out.println("CONTRACT EMPLOYEE");
        e = c;
        e.display();
        System.out.println("Salary: Rs." + e.calculateSalary());
        System.out.println();
        System.out.println("INTERN");
        e = i;
        e.display();
        System.out.println("Salary: Rs." + e.calculateSalary());
    }
}
