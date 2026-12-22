abstract class Employee {
    int employeeId;
    String name;
    int totalDays;
    int presentDays;
    double salary;
    final String policyCode = "ATT2026";

    Employee(int employeeId, String name, int totalDays, int presentDays, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.totalDays = totalDays;
        this.presentDays = presentDays;
        this.salary = salary;
    }

    void recordAttendance() {
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + (totalDays - presentDays));
    }

    abstract double calculateDeduction();
    void generateReport() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Policy Code: " + policyCode);
        recordAttendance();
        System.out.println("Salary: Rs." + salary);
        System.out.println("Salary Deduction: Rs." + calculateDeduction());
        System.out.println("Final Salary: Rs." +  (salary - calculateDeduction()));
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(int id, String name, int total, int present, double salary) {
        super(id, name, total, present, salary);
    }

    @Override
    double calculateDeduction() {
        double perDaySalary = salary / totalDays;
        int absentDays = totalDays - presentDays;
        return absentDays * perDaySalary;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(int id, String name, int total, int present, double salary) {
        super(id, name, total, present, salary);
    }

    @Override
    double calculateDeduction() {
        double perDaySalary = salary / totalDays;
        int absentDays = totalDays - presentDays;
        return absentDays * perDaySalary * 1.5;
    }
}


public class EmployeeAttendanceSystem {

    public static void main(String[] args) {
        Employee e1 = new PermanentEmployee( 101, "Ravi", 30, 25, 30000);
        Employee e2 = new ContractEmployee( 102, "Kumar", 30, 26, 20000);
        System.out.println("---- PERMANENT EMPLOYEE ----");
        e1.generateReport();
        System.out.println("\n---- CONTRACT EMPLOYEE ----");
        e2.generateReport();
    }
}
