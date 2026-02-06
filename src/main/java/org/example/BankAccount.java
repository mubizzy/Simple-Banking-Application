package org.example;

/**
 * Represents a bank account with basic operations.
 * Supports deposit, withdrawal, and balance checking with error handling.
 */
public class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;

    /**
     * Creates a new bank account with the specified details.
     *
     * @param accountNumber unique account identifier
     * @param accountHolder name of the account owner
     * @param initialBalance starting balance (must be non-negative)
     * @throws IllegalArgumentException if initial balance is negative
     */
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    /**
     * Creates a new bank account with zero initial balance.
     *
     * @param accountNumber unique account identifier
     * @param accountHolder name of the account owner
     */
    public BankAccount(String accountNumber, String accountHolder) {
        this(accountNumber, accountHolder, 0.0);
    }

    /**
     * Deposits money into the account.
     *
     * @param amount the amount to deposit (must be positive)
     * @throws IllegalArgumentException if amount is not positive
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        System.out.printf("✓ Successfully deposited $%.2f%n", amount);
        System.out.printf("  New balance: $%.2f%n", balance);
    }

    /**
     * Withdraws money from the account.
     *
     * @param amount the amount to withdraw (must be positive and not exceed balance)
     * @throws IllegalArgumentException if amount is not positive
     * @throws InsufficientFundsException if amount exceeds available balance
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                String.format("Insufficient funds. Requested: $%.2f, Available: $%.2f", amount, balance)
            );
        }
        balance -= amount;
        System.out.printf("✓ Successfully withdrew $%.2f%n", amount);
        System.out.printf("  Remaining balance: $%.2f%n", balance);
    }

    /**
     * Returns the current balance.
     *
     * @return current account balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Displays the current balance to the console.
     */
    public void checkBalance() {
        System.out.println("━".repeat(40));
        System.out.printf("  Account: %s%n", accountNumber);
        System.out.printf("  Holder:  %s%n", accountHolder);
        System.out.printf("  Balance: $%.2f%n", balance);
        System.out.println("━".repeat(40));
    }

    /**
     * Returns the account number.
     *
     * @return account number
     */
    public String getAccountNumber() {
        return accountNumber;
    }

    /**
     * Returns the account holder's name.
     *
     * @return account holder name
     */
    public String getAccountHolder() {
        return accountHolder;
    }

    @Override
    public String toString() {
        return String.format("BankAccount[number=%s, holder=%s, balance=$%.2f]",
                accountNumber, accountHolder, balance);
    }
}
