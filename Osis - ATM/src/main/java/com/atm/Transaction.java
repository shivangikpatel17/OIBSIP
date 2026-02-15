package com.atm;

import java.time.LocalDateTime;

/**
 * Represents a single transaction in the account history.
 */
public class Transaction {

    public enum Type {
        DEPOSIT,
        WITHDRAW,
        TRANSFER_OUT,
        TRANSFER_IN
    }

    private final LocalDateTime timestamp;
    private final Type type;
    private final double amount;
    private final double balanceAfter;
    private final String description;

    public Transaction(Type type, double amount, double balanceAfter, String description) {
        this.timestamp = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.description = description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Type getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format(
                "%s | %-12s | Amount: %.2f | Balance: %.2f | %s",
                timestamp,
                type,
                amount,
                balanceAfter,
                description == null ? "" : description
        );
    }
}

