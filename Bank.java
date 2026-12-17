

class BankAccount {

    int accountNumber;
    double balance;
    static double annualInterestRate = 6.0;

    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
        System.out.println("Annual Interest Rate: " + annualInterestRate + "%");
        System.out.println();
    }

    static void changeInterestRate(double newRate) {
        annualInterestRate = newRate;
    }

    static double calculateInterest(BankAccount account) {
        return account.balance * annualInterestRate / 100;
    }
}

public class Bank {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(101, 50000);
        BankAccount a2 = new BankAccount(102, 80000);
        System.out.println("Before Changing Interest Rate");
        System.out.println("-----------------------------");
        a1.display();
        a2.display();
        System.out.println("Interest for Account 101: Rs." + BankAccount.calculateInterest(a1));
        System.out.println("Interest for Account 102: Rs." + BankAccount.calculateInterest(a2));
        BankAccount.changeInterestRate(8.0);
        System.out.println("\nAfter Changing Interest Rate");
        System.out.println("----------------------------");
        a1.display();
        a2.display();
        System.out.println("Interest for Account 101: Rs." + BankAccount.calculateInterest(a1));
        System.out.println("Interest for Account 102: Rs."  + BankAccount.calculateInterest(a2));
        BankAccount a3 = new BankAccount(103, 100000);
        System.out.println("\nNew Account Details");
        System.out.println("-------------------");
        a3.display();
        System.out.println("Interest for Account 103: Rs." + BankAccount.calculateInterest(a3));
    }
}
