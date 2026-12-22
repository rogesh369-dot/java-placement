abstract class Patient {
    protected final int patientId;
    protected String name;
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    abstract void calculateCharge();
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}

class Inpatient extends Patient {
    private int days;
    private double roomCharge;
    private double treatmentCharge;
    Inpatient(int patientId, String name, int days, double roomCharge, double treatmentCharge) {
        super(patientId, name);
        this.days = days;
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    void calculateCharge() {
        double total = (days * roomCharge) + treatmentCharge;
        System.out.println("Patient Type: Inpatient");
        System.out.println("Number of Days: " + days);
        System.out.println("Room Charge: Rs." + roomCharge);
        System.out.println("Treatment Charge: Rs." + treatmentCharge);
        System.out.println("Total Hospital Charge: Rs." + total);
    }
}

class Outpatient extends Patient {
    private double consultationFee;
    private double medicineCharge;
    Outpatient(int patientId, String name, double consultationFee, double medicineCharge) {
        super(patientId, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    void calculateCharge() {
        double total = consultationFee + medicineCharge;
        System.out.println("Patient Type: Outpatient");
        System.out.println("Consultation Fee: Rs." + consultationFee);
        System.out.println("Medicine Charge: Rs." + medicineCharge);
        System.out.println("Total Hospital Charge: Rs." + total);
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Inpatient p1 = new Inpatient( 101, "Ramesh", 3, 2000, 1500 );
        Outpatient p2 = new Outpatient( 102, "Kumar", 500, 300 );
        System.out.println("===== INPATIENT DETAILS =====");
        p1.displayDetails();
        p1.calculateCharge();
        System.out.println();
        System.out.println("===== OUTPATIENT DETAILS =====");
        p2.displayDetails();
        p2.calculateCharge();
    }
}
