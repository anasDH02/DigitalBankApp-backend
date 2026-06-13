package com.oracle.digitalbankappbackend.exceptions;

/**
 * @author {ANAS DR}
 **/
public class BalanceNotSufficientException extends RuntimeException {
    public BalanceNotSufficientException(String message) {
        super(message);
    }
}
