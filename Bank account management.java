// Filename: BankAccountManagement.java
// Author: Your Name
// Project: Bank Account Management System using Java
// Description: A simple console-based bank account system supporting account creation, deposit, withdrawal, and balance check.

import java.util.ArrayList;
import java.util.Scanner;

public class BankAccountManagement {

    // Inner class representing a bank account
    static class BankAccount {
        private String accountHolderName;
        private String accountNumber;
        private double balance;

        // Constructor
        public BankAccount(String accountHolderName, String accountNumber, double initialBalance) {
            this.accountHolderName = accountHolderName;
            this.accountNumber = accountNumber;
            this.balance = initialBalance;
        }

        // Deposit money
        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
                System.out.println("✅ Deposit successful! New balance: ₹" + balance);
            } else {
                System.out.println("⚠️ Invalid deposit amount!");
            }
        }

        // Withdraw money
        public void withdraw(double amount) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("✅ Withdrawal successful! Remaining balance: ₹" + balance);
            } else if (amount > balance) {
                System.out.println("⚠️ Insufficient funds!");
            } else {
                System.out.println("⚠️ Invalid withdrawal amount!");
            }
        }

        // Check balance
        public void checkBalance() {
            System.out.println("💰 Current balance: ₹" + balance);
        }

        // Display account details
        public void displayAccountDetails() {
            System.out.println("\n--- Account Details ---");
            System.out.println("👤 Account Holder: " + accountHolderName);
            System.out.println("🏦 Account Number: " + accountNumber);
            System.out.println("💰 Balance: ₹" + balance);
            System.out.println("------------------------\n");
        }

        public String getAccountNumber() {
            return accountNumber;
        }
    }

    // ========== MAIN PROGRAM ==========

    private static ArrayList<BankAccount> accounts = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== 🏦 BANK ACCOUNT MANAGEMENT SYSTEM =====");
            System.out.println("1. Create New Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Exit");
            System.out.print("👉 Enter your choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> checkBalance();
                case 5 -> viewAccountDetails();
                case 6 -> System.out.println("👋 Thank you for using our Bank System!");
                default -> System.out.println("⚠️ Invalid choice! Try again.");
            }
        } while (choice != 6);
    }

    // Create a new bank account
    private static void createAccount() {
        System.out.print("Enter account holder name: ");
        sc.nextLine(); // consume newline
        String name = sc.nextLine();
        System.out.print("Enter account number: ");
        String accNum = sc.nextLine();
        System.out.print("Enter initial deposit: ₹");
        double balance = sc.nextDouble();

        BankAccount account = new BankAccount(name, accNum, balance);
        accounts.add(account);
        System.out.println("🎉 Account created successfully!");
    }

    // Helper: find account by account number
    private static BankAccount findAccount(String accNum) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accNum)) {
                return account;
            }
        }
        System.out.println("⚠️ Account not found!");
        return null;
    }

    // Deposit
    private static void depositMoney() {
        System.out.print("Enter account number: ");
        sc.nextLine();
        String accNum = sc.nextLine();
        BankAccount account = findAccount(accNum);
        if (account != null) {
            System.out.print("Enter deposit amount: ₹");
            double amount = sc.nextDouble();
            account.deposit(amount);
        }
    }

    // Withdraw
    private static void withdrawMoney() {
        System.out.print("Enter account number: ");
        sc.nextLine();
        String accNum = sc.nextLine();
        BankAccount account = findAccount(accNum);
        if (account != null) {
            System.out.print("Enter withdrawal amount: ₹");
            double amount = sc.nextDouble();
            account.withdraw(amount);
        }
    }

    // Check balance
    private static void checkBalance() {
        System.out.print("Enter account number: ");
        sc.nextLine();
        String accNum = sc.nextLine();
        BankAccount account = findAccount(accNum);
        if (account != null) {
            account.checkBalance();
        }
    }

    // View account details
    private static void viewAccountDetails() {
        System.out.print("Enter account number: ");
        sc.nextLine();
        String accNum = sc.nextLine();
        BankAccount account = findAccount(accNum);
        if (account != null) {
            account.displayAccountDetails();
        }
    }
}