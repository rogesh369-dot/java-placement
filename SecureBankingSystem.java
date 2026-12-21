
abstract class BankAccount {

    final int accountNumber;
    final double MINIMUM_BALANCE = 1000.0;
    protected double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MINIMUM_BALANCE) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful: Rs." + amount);
        } else {
            System.out.println("Withdrawal denied! Minimum balance of Rs." + MINIMUM_BALANCE + " must be maintained.");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful: Rs." + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

public class SecureBankingSystem {

    public static void main(String[] args) {
        SavingsAccount savings =  new SavingsAccount(10101, 10000);
        CurrentAccount current = new CurrentAccount(20202, 15000);
        System.out.println("=== Savings Account ===");
        savings.deposit(2000);
        savings.withdraw(3000);
        savings.displayBalance();
        System.out.println();
        System.out.println("=== Current Account ===");
        current.deposit(5000);
        current.withdraw(18000);
        current.displayBalance();
    }
}
