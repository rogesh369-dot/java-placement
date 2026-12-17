class ShoppingCart {

    static int totalProducts = 0;
    String customerName;
    int productCount;
    ShoppingCart(String customerName) {
        this.customerName = customerName;
        this.productCount = 0;
    }

    void addProducts(int count) {
        productCount = productCount + count;
        totalProducts = totalProducts + count;
    }

    void displayCart() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Products in Cart: " + productCount);
        System.out.println("--------------------------");
    }

    static void displayTotalProducts() {
        System.out.println("Total Products Added by All Customers: "
                           + totalProducts);
    }
}

public class OnlineShoppingCart {
    public static void main(String[] args) {
        ShoppingCart c1 = new ShoppingCart("Arun");
        ShoppingCart c2 = new ShoppingCart("Bala");
        ShoppingCart c3 = new ShoppingCart("Kumar");
        c1.addProducts(3);
        c2.addProducts(5);
        c3.addProducts(2);
        System.out.println("ONLINE SHOPPING CART DETAILS");
        System.out.println("=============================");
        c1.displayCart();
        c2.displayCart();
        c3.displayCart();
        System.out.println("OVERALL PRODUCT COUNT");
        ShoppingCart.displayTotalProducts();
    }
}
