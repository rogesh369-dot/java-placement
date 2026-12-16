
class BankAccountt {
    int accountNumber;
    String holderName;
    double balance;

    BankAccountt(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccountt(BankAccountt account) {
        this.accountNumber = account.accountNumber;
        this.holderName = account.holderName;
        this.balance = account.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

class SavingsAccount extends BankAccountt {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccountt account, double interestRate,
                   double minimumBalance) {
        super(account);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal rejected!");
            System.out.println("Minimum balance must be maintained.");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;

        System.out.println("Interest credited: " + interest);
    }

    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankAccount {
    public static void main(String[] args) {

        BankAccountt account = new BankAccountt(101, "Ravi", 10000);
        SavingsAccount savings = new SavingsAccount(account, 5, 2000);
        System.out.println("Savings Account Details:");
        savings.display();
        System.out.println("\nFirst Withdrawal: 3000");
        savings.withdraw(3000);
        System.out.println("Current Balance: " + savings.balance);
        System.out.println("\nSecond Withdrawal: 6000");
        savings.withdraw(6000);
        System.out.println("Current Balance: " + savings.balance);
        System.out.println("\nCrediting Interest:");
        savings.creditInterest();
        System.out.println("Final Balance: " + savings.balance);
    }
}
