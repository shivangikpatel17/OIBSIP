package com.atm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a bank account with balance and transaction history.
 */
public class Account {

    private final String accountNumber;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        addTransaction(new Transaction(
                Transaction.Type.DEPOSIT,
                amount,
                balance,
                "Cash deposit"
        ));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        balance -= amount;
        addTransaction(new Transaction(
                Transaction.Type.WITHDRAW,
                amount,
                balance,
                "Cash withdrawal"
        ));
    }

    public void transferTo(Account target, double amount) {
        if (target == null) {
            throw new IllegalArgumentException("Target account cannot be null.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        // Deduct from this account
        balance -= amount;
        addTransaction(new Transaction(
                Transaction.Type.TRANSFER_OUT,
                amount,
                balance,
                "Transfer to account " + target.getAccountNumber()
        ));

        // Credit to target account
        target.balance += amount;
        target.addTransaction(new Transaction(
                Transaction.Type.TRANSFER_IN,
                amount,
                target.balance,
                "Transfer from account " + this.accountNumber
        ));
    }

    private void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }
}

