
abstract class Payment {

    final String transactionId;
    double amount;
    Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (transactionId != null && !transactionId.isEmpty() && amount > 0) {
            System.out.println("Transaction is valid");
        } else {
            System.out.println("Invalid transaction");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing Credit Card Payment");
        System.out.println("Amount: Rs." + amount);
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing UPI Payment");
        System.out.println("Amount: Rs." + amount);
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Processing Net Banking Payment");
        System.out.println("Amount: Rs." + amount);
    }
}

public class ECommercePaymentGateway {

    public static void main(String[] args) {
        Payment p1 = new CreditCard("CC101", 5000);
        Payment p2 = new UPI("UPI102", 2000);
        Payment p3 = new NetBanking("NB103", 3000);
        System.out.println("---- Credit Card Payment ----");
        p1.processPayment();
        System.out.println("\n---- UPI Payment ----");
        p2.processPayment();
        System.out.println("\n---- Net Banking Payment ----");
        p3.processPayment();
    }
}
