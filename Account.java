import java.util.ArrayList;
import java.util.List;

// Account class
public class Account {
    private String accountHolder;
    private String accountNumber;
    private double balance;
    private List<String> transactionHistory;

    // Constructor
    public Account(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: $" + initialBalance);
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        transactionHistory.add("Deposited: $" + amount);
        System.out.println("Successfully deposited $" + amount);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Withdrawal failed.");
            return;
        }
        balance -= amount;
        transactionHistory.add("Withdrew: $" + amount);
        System.out.println("Successfully withdrew $" + amount);
    }

    // Get current balance
    public double getBalance() {
        return balance;
    }

    // Print transaction history
    public void printTransactionHistory() {
        System.out.println("\nTransaction History for " + accountHolder + ":");
        for (String transaction : transactionHistory) {
            System.out.println(transaction);
        }
    }

    // Main method to test the class
    public static void main(String[] args) {
        Account acc = new Account("John Doe", "123456789", 1000.0);

        acc.deposit(500.0);
        acc.withdraw(200.0);
        acc.withdraw(1500.0); // Should fail due to insufficient funds
        acc.deposit(-50);     // Should be rejected

        System.out.println("\nFinal Balance: $" + acc.getBalance());

        acc.printTransactionHistory();
    }
}
