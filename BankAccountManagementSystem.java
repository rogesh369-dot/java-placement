
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Insufficient balance!");
            return balance;
        }
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Available Balance: Rs." + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal rejected! Minimum balance of Rs.5000 must be maintained.");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal rejected! Overdraft limit exceeded.");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            return balance;
        } else {
            System.out.println("Withdrawal rejected! Senior citizen benefit limit exceeded.");
            return balance;
        }
    }
}

public class BankAccountManagementSystem {

    public static void main(String[] args) {
        BankAccount account;
        System.out.println("SAVINGS ACCOUNT");
        account = new SavingsAccount(101, 20000);
        account.display();
        System.out.println("Remaining Balance: Rs." + account.withdraw(10000));
        System.out.println();
        System.out.println("CURRENT ACCOUNT");
        account = new CurrentAccount(102, 30000);
        account.display();
        System.out.println("Remaining Balance: Rs." + account.withdraw(60000));
        System.out.println();
        System.out.println("SENIOR CITIZEN ACCOUNT");
        account = new SeniorCitizenAccount(103, 15000);
        account.display();
        System.out.println("Remaining Balance: Rs." + account.withdraw(16000));
    }
}
