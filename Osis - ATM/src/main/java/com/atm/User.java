package com.atm;

/**
 * Represents a user of the ATM system.
 * For this demo, a User has a userId, a PIN and a single Account.
 */
public class User {

    private final String userId;
    private final String pin;
    private final Account account;

    public User(String userId, String pin, Account account) {
        this.userId = userId;
        this.pin = pin;
        this.account = account;
    }

    public String getUserId() {
        return userId;
    }

    public boolean validatePin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    public Account getAccount() {
        return account;
    }
}

