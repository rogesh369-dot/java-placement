
class Product {
    static double taxPercentage;
    static {
        taxPercentage = 18.0;
        System.out.println("Inventory Management System Initialized!");
        System.out.println("Initial Tax Percentage: " + taxPercentage + "%");
        System.out.println("--------------------------------------");
    }

    int productId;
    String name;
    double price;
    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static void updateTax(double newTax) {
        taxPercentage = newTax;
        System.out.println("Tax Percentage Updated to: " + taxPercentage + "%");
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Original Price: Rs. " + price);
        System.out.println("Tax: " + taxPercentage + "%");
        System.out.println("Final Price: Rs. "
                + calculateFinalPrice(price));
        System.out.println("------------------------------");
    }
}

public class ProductInventoryManagement {
    public static void main(String[] args) {
        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 5000);
        System.out.println("\nPRODUCT DETAILS BEFORE TAX REVISION");
        System.out.println("===================================");
        p1.display();
        p2.display();
        p3.display();
        System.out.println("\nAFTER TAX REVISION");
        Product.updateTax(12.0);
        System.out.println("\nUPDATED PRODUCT DETAILS");
        System.out.println("=======================");
        p1.display();
        p2.display();
        p3.display();
        System.out.println("PRICE CALCULATION WITHOUT OBJECT");
        double finalPrice = Product.calculateFinalPrice(10000);
        System.out.println("Original Price: Rs. 10000");
        System.out.println("Final Price: Rs. " + finalPrice);
    }
}
