package com.oracle.digitalbankappbackend.exceptions;

/**
 * @author {ANAS DR}
 **/
public class BankAccountNotFoundException extends RuntimeException {

    public BankAccountNotFoundException(String message) {
        super(message);
    }
}
