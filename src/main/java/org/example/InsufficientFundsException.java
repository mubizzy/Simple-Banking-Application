package org.example;

/**
 * Exception thrown when a withdrawal amount exceeds the available balance.
 */
public class InsufficientFundsException extends Exception {
    
    public InsufficientFundsException(String message) {
        super(message);
    }
}
