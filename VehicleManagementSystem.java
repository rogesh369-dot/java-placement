
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine is starting");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle Details");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine started using ignition");
    }

    @Override
    public double calculateMileage() {
        return 18.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Petrol Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre");
    }
}

class ElectricCar extends Vehicle {

    @Override
    protected void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 6.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Electric Car");
        System.out.println("Mileage: " + calculateMileage() + " km/kWh");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine and electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 25.0;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Vehicle Type: Hybrid Car");
        System.out.println("Mileage: " + calculateMileage() + " km/litre (combined estimate)");
    }
}

public class VehicleManagementSystem {

    public static void main(String[] args) {
        Vehicle v;
        System.out.println("PETROL CAR");
        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();
        System.out.println();
        System.out.println("ELECTRIC CAR");
        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();
        System.out.println();
        System.out.println("HYBRID CAR");
        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage());
        v.displayVehicleDetails();
        v.serviceVehicle();
    }
}
