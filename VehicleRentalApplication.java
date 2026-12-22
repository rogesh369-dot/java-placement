abstract class Vehicle {
    protected final String registrationNumber;
    protected double rentalRate;
    Vehicle(String registrationNumber, double rentalRate) {
        this.registrationNumber = registrationNumber;
        this.rentalRate = rentalRate;
    }
    abstract void calculateRental(int days);
    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {
    Car(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }
    @Override
    void calculateRental(int days) {
        double totalAmount = rentalRate * days;
        double additionalCharge = 500;
        totalAmount = totalAmount + additionalCharge;
        System.out.println("Vehicle Type: Car");
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: Rs." + totalAmount);
    }
}

class Bike extends Vehicle {
    Bike(String registrationNumber, double rentalRate) {
        super(registrationNumber, rentalRate);
    }

    @Override
    void calculateRental(int days) {
        double totalAmount = rentalRate * days;
        double discount = totalAmount * 0.10;
        totalAmount = totalAmount - discount;
        System.out.println("Vehicle Type: Bike");
        System.out.println("Rental Days: " + days);
        System.out.println("Total Rental Amount: Rs." + totalAmount);
    }
}

public class VehicleRentalApplication {

    public static void main(String[] args) {
        Car car = new Car("TN38AB1234", 2000);
        Bike bike = new Bike("TN38CD5678", 500);
        System.out.println("===== CAR DETAILS =====");
        car.displayDetails();
        car.calculateRental(3);
        System.out.println();
        System.out.println("===== BIKE DETAILS =====");
        bike.displayDetails();
        bike.calculateRental(3);
    }
}
