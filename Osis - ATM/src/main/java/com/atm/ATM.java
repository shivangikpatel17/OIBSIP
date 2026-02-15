package com.atm;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Core ATM class: handles login, menu display and operations.
 */
public class ATM {

    private final Scanner scanner;
    private final User demoUser;
    private final Account transferTargetAccount;

    public ATM() {
        this.scanner = new Scanner(System.in);

        // Demo setup: one user with one account and a dummy target account for transfers.
        Account userAccount = new Account("0001", 1000.00); // initial balance
        this.demoUser = new User("shivangi", "1492", userAccount);

        // A second account to receive transfers (for demonstration only).
        this.transferTargetAccount = new Account("0002", 500.00);
    }

    /**
     * Start the ATM application: login and show main menu.
     */
    public void start() {
        System.out.println("===== Welcome to the ATM =====");
        if (!authenticate()) {
            System.out.println("Too many failed attempts. Exiting.");
            return;
        }

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    showTransactionHistory();
                    break;
                case 2:
                    handleWithdraw();
                    break;
                case 3:
                    handleDeposit();
                    break;
                case 4:
                    handleTransfer();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select from 1 to 5.");
            }
            System.out.println();
        }
    }

    private boolean authenticate() {
        int attempts = 0;
        final int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.print("Enter user ID: ");
            String userId = scanner.nextLine().trim();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine().trim();

            if (demoUser.getUserId().equals(userId) && demoUser.validatePin(pin)) {
                System.out.println("Login successful.\n");
                return true;
            } else {
                attempts++;
                System.out.println("Invalid user ID or PIN. Attempts left: " + (maxAttempts - attempts));
            }
        }

        return false;
    }

    private void printMenu() {
        System.out.println("===== ATM Menu =====");
        System.out.println("1. Transaction History");
        System.out.println("2. Withdraw");
        System.out.println("3. Deposit");
        System.out.println("4. Transfer");
        System.out.println("5. Quit");
        System.out.println("--------------------");
        System.out.printf("Current Balance: %.2f%n", demoUser.getAccount().getBalance());
    }

    private void showTransactionHistory() {
        List<Transaction> transactions = demoUser.getAccount().getTransactions();
        System.out.println("===== Transaction History =====");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction t : transactions) {
                System.out.println(t);
            }
        }
    }

    private void handleWithdraw() {
        double amount = readDouble("Enter amount to withdraw: ");
        try {
            demoUser.getAccount().withdraw(amount);
            System.out.printf("Withdrawal successful. New balance: %.2f%n",
                    demoUser.getAccount().getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }
    }

    private void handleDeposit() {
        double amount = readDouble("Enter amount to deposit: ");
        try {
            demoUser.getAccount().deposit(amount);
            System.out.printf("Deposit successful. New balance: %.2f%n",
                    demoUser.getAccount().getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Deposit failed: " + ex.getMessage());
        }
    }

    private void handleTransfer() {
        System.out.println("Transfer will be made from your account "
                + demoUser.getAccount().getAccountNumber()
                + " to account " + transferTargetAccount.getAccountNumber() + ".");

        double amount = readDouble("Enter amount to transfer: ");
        try {
            demoUser.getAccount().transferTo(transferTargetAccount, amount);
            System.out.printf("Transfer successful. Your new balance: %.2f%n",
                    demoUser.getAccount().getBalance());
            System.out.printf("Target account (%s) balance: %.2f%n",
                    transferTargetAccount.getAccountNumber(),
                    transferTargetAccount.getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Transfer failed: " + ex.getMessage());
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid numeric amount.");
            }
        }
    }
}

