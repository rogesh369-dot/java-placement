
class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    Vehicle() {
        System.out.println("Vehicle default constructor called");
        registrationNumber = "Not Assigned";
        brand = "Unknown";
        rentPerDay = 0;
    }

    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle parameterized constructor called");
        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor called");
        this.registrationNumber = v.registrationNumber;
        this.brand = v.brand;
        this.rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }

    double calculateRent(int days) {
        return rentPerDay * days;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor called");
        seats = 0;
        ac = false;
    }

    Car(String registrationNumber, String brand,double rentPerDay, int seats, boolean ac) {
        super(registrationNumber, brand, rentPerDay);
        System.out.println("Car parameterized constructor called");
        this.seats = seats;
        this.ac = ac;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car copy constructor called");
        this.seats = c.seats;
        this.ac = c.ac;
    }

    @Override
    double calculateRent(int days) {
        double rent = rentPerDay * days;
        if (ac) {
            rent = rent + (rent * 0.10);
        }
        return rent;
    }
    void displayCar() {
        display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        System.out.println("\n--- Fully Specified Car ---");
        Car car1 = new Car("TN38AB1234", "Toyota", 2000, 5, true);
        car1.displayCar();
        System.out.println("Rent for 3 days: " + car1.calculateRent(3));
        System.out.println("\n--- Placeholder Car ---");
        Car car2 = new Car();
        car2.displayCar();
        System.out.println("\n--- Cloned Car ---");
        Car car3 = new Car(car1);
        car3.displayCar();
        System.out.println("Rent for 2 days: " + car3.calculateRent(2));
    }
}
