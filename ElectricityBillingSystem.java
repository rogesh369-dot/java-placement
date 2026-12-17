
class ElectricityConsumer {
    static double pricePerUnit = 5.50;
    int consumerNumber;
    double unitsConsumed;

    ElectricityConsumer(int consumerNumber, double unitsConsumed) {
        this.consumerNumber = consumerNumber;
        this.unitsConsumed = unitsConsumed;
    }

    static void updateRate(double newRate) {
        pricePerUnit = newRate;
        System.out.println("Electricity rate updated to Rs. " + pricePerUnit);
    }

    static double calculateBill(double units) {
        return units * pricePerUnit;
    }

    void displayBill() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units Consumed: " + unitsConsumed);
        System.out.println("Price Per Unit: Rs. " + pricePerUnit);
        System.out.println("Bill Amount: Rs. " + calculateBill(unitsConsumed));
        System.out.println("-----------------------------");
    }
}

public class ElectricityBillingSystem {
    public static void main(String[] args) {
        ElectricityConsumer c1 = new ElectricityConsumer(101, 100);
        ElectricityConsumer c2 = new ElectricityConsumer(102, 150);
        ElectricityConsumer c3 = new ElectricityConsumer(103, 200);
        System.out.println("ELECTRICITY BILLING SYSTEM");
        System.out.println("==========================");
        System.out.println("\nBILLS BEFORE RATE REVISION");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();
        System.out.println("\nAFTER RATE REVISION");
        ElectricityConsumer.updateRate(6.50);
        System.out.println("\nUPDATED CONSUMER BILLS");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();
        System.out.println("BILL CALCULATION WITHOUT OBJECT");
        System.out.println("Bill for 250 units: Rs. " + ElectricityConsumer.calculateBill(250));
    }
}
