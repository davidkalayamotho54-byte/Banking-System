
package BankingSystem;

public class Account {

    private int accountNumber;
    private double balance;
    private String branch;
    private Customer customer;

    // Constructor
    public Account(int accountNumber, double balance,
                   String branch, Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "An account must belong to a customer.");
        }

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Opening balance cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.branch = branch;
        this.customer = customer;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getBranch() {
        return branch;
    }

    public Customer getCustomer() {
        return customer;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive.");
        }

        balance = balance + amount;
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive.");
        }

        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient balance.");
        }

        balance = balance - amount;
    }

    // Update branch
    public void setBranch(String branch) {
        this.branch = branch;
    }
}
