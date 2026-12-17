
class Vehicle {
    static int totalVehicles = 0;
    String registrationNumber;
    String vehicleType;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("--------------------------");
    }

    static void displayTotalVehicles() {
        System.out.println("Total Registered Vehicles: " + totalVehicles);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }
}

public class VehicleRentalManagement {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus");
        System.out.println("VEHICLE RENTAL MANAGEMENT SYSTEM");
        System.out.println("================================");
        v1.display();
        v2.display();
        v3.display();
        v4.display();
        Vehicle.displayTotalVehicles();
        System.out.println("\nVEHICLE CATEGORY COMPARISON");
        System.out.println("Vehicle 1 and Vehicle 2: " + Vehicle.compareCategory(v1, v2));
        System.out.println("Vehicle 1 and Vehicle 3: "  + Vehicle.compareCategory(v1, v3));
        System.out.println("Vehicle 2 and Vehicle 4: "  + Vehicle.compareCategory(v2, v4));
    }
}
