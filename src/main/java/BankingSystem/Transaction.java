package BankingSystem;

import java.time.LocalDateTime;

public class Transaction {

    private int transactionId;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;
    private Account account;

    public Transaction(int transactionId, String transactionType,
                       double amount, Account account,
                       LocalDateTime transactionDate) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transaction amount must be positive.");
        }

        if (account == null) {
            throw new IllegalArgumentException(
                    "Transaction must belong to an account.");
        }

        if (transactionDate == null) {
            throw new IllegalArgumentException(
                    "Transaction date cannot be null.");
        }

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.account = account;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public Account getAccount() {
        return account;
    }
}