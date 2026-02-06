package org.example;

import java.util.Scanner;

/**
 * Simple Banking Application - Console-based banking simulation.
 * Allows users to create an account and perform basic banking operations.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static BankAccount account;

    public static void main(String[] args) {
        printWelcomeBanner();
        createAccount();
        runMainLoop();
        System.out.println("\n👋 Thank you for using Simple Banking. Goodbye!");
        scanner.close();
    }

    /**
     * Displays the welcome banner.
     */
    private static void printWelcomeBanner() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║       🏦 SIMPLE BANKING APPLICATION 🏦      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Creates a new bank account with user input.
     */
    private static void createAccount() {
        System.out.println("📝 Let's set up your account\n");
        
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            name = "Account Holder";
        }
        
        System.out.print("Enter initial deposit amount ($): ");
        double initialDeposit = readPositiveDouble();
        
        // Generate a random account number
        String accountNumber = generateAccountNumber();
        
        account = new BankAccount(accountNumber, name, initialDeposit);
        
        System.out.println("\n✅ Account created successfully!");
        account.checkBalance();
    }

    /**
     * Generates a random 10-digit account number.
     */
    private static String generateAccountNumber() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append((int) (Math.random() * 10));
        }
        return sb.toString();
    }

    /**
     * Main application loop for handling user transactions.
     */
    private static void runMainLoop() {
        boolean running = true;
        
        while (running) {
            printMenu();
            int choice = readMenuChoice();
            
            switch (choice) {
                case 1 -> handleDeposit();
                case 2 -> handleWithdraw();
                case 3 -> account.checkBalance();
                case 4 -> running = false;
                default -> System.out.println("⚠️  Invalid option. Please try again.");
            }
        }
    }

    /**
     * Displays the main menu options.
     */
    private static void printMenu() {
        System.out.println("\n┌────────────────────────────────────────────┐");
        System.out.println("│              📋 MAIN MENU                  │");
        System.out.println("├────────────────────────────────────────────┤");
        System.out.println("│  1. 💵 Deposit                             │");
        System.out.println("│  2. 💸 Withdraw                            │");
        System.out.println("│  3. 💰 Check Balance                       │");
        System.out.println("│  4. 🚪 Exit                                │");
        System.out.println("└────────────────────────────────────────────┘");
        System.out.print("Select an option (1-4): ");
    }

    /**
     * Reads and validates menu choice input.
     */
    private static int readMenuChoice() {
        try {
            String input = scanner.nextLine().trim();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Handles the deposit transaction.
     */
    private static void handleDeposit() {
        System.out.println("\n--- 💵 DEPOSIT ---");
        System.out.print("Enter deposit amount ($): ");
        
        double amount = readPositiveDouble();
        if (amount > 0) {
            try {
                account.deposit(amount);
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }

    /**
     * Handles the withdrawal transaction.
     */
    private static void handleWithdraw() {
        System.out.println("\n--- 💸 WITHDRAW ---");
        System.out.printf("Available balance: $%.2f%n", account.getBalance());
        System.out.print("Enter withdrawal amount ($): ");
        
        double amount = readPositiveDouble();
        if (amount > 0) {
            try {
                account.withdraw(amount);
            } catch (InsufficientFundsException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
        }
    }

    /**
     * Reads and validates a positive double value from user input.
     */
    private static double readPositiveDouble() {
        try {
            String input = scanner.nextLine().trim();
            double value = Double.parseDouble(input);
            if (value < 0) {
                System.out.println("⚠️  Amount cannot be negative. Using 0.");
                return 0;
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("⚠️  Invalid number format. Using 0.");
            return 0;
        }
    }
}
