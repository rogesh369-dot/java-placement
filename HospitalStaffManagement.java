
import java.util.ArrayList;

class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;
    int patientsSeen;

    Doctor(int id, String name, double salary, String specialization, double consultationFee, int patientsSeen) {

        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculatePay() {
        return salary + (consultationFee * patientsSeen);
    }

    @Override
    void display() {
        System.out.println("\n--- Doctor Details ---");
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Patients Seen: " + patientsSeen);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;
    Nurse(int id, String name, double salary,
          String shift, int wardNumber) {

        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
    }

    @Override
    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 3000;
        }

        return salary;
    }

    @Override
    void display() {
        System.out.println("\n--- Nurse Details ---");
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward Number: " + wardNumber);
        System.out.println("Total Pay: " + calculatePay());
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary, String labName, int certifications) {

        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
    }

    @Override
    double calculatePay() {
        return salary + (certifications * 1000);
    }

    @Override
    void display() {
        System.out.println("\n--- Technician Details ---");
        super.display();
        System.out.println("Lab Name: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("Total Pay: " + calculatePay());
    }
}

// Main class
public class HospitalStaffManagement {
    public static void main(String[] args) {
        ArrayList<Staff> staffList = new ArrayList<>();
        staffList.add(new Doctor(
            101, "Arun", 50000,
            "Cardiologist", 500, 20
        ));

        staffList.add(new Nurse(
            102, "Priya", 25000,
            "Night", 5
        ));

        staffList.add(new Technician(
            103, "Kumar", 30000,
            "Blood Testing Lab", 3
        ));

        staffList.add(new Nurse(
            104, "Divya", 28000,
            "Day", 3
        ));

        System.out.println("===== HOSPITAL PAYROLL REPORT =====");
        double totalPayroll = 0;
        for (Staff s : staffList) {
            s.display();
            totalPayroll += s.calculatePay();
        }

        System.out.println("\n===== TOTAL PAYROLL =====");
        System.out.println("Total Hospital Salary: " +
                totalPayroll);
    }
}
