
class Employeee {
    int id;
    String name;
    double basicSalary;

    Employeee() {
        id = 0;
        name = "Not Assigned";
        basicSalary = 0.0;
    }

    Employeee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employeee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        bonusPercentage = 0.0;
        teamSize = 0;
    }

    Manager(int id, String name, double basicSalary,double bonusPercentage, int teamSize) {
        super(id, name, basicSalary);
        this.bonusPercentage = bonusPercentage;
        this.teamSize = teamSize;
    }

    double calculateSalary() {
        double bonus = basicSalary * bonusPercentage / 100;
        return basicSalary + bonus;
    }

    void displayDetails() {
        displayEmployee();
        System.out.println("Bonus Percentage: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class E {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Arun", 50000, 20, 5);
        System.out.println("Manager 1 Details");
        m1.displayDetails();
        System.out.println("\n----------------------");
        Manager m2 = new Manager();
        System.out.println("Manager 2 Details");
        m2.displayDetails();
    }
}
