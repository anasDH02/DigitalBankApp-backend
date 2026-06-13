package com.oracle.digitalbankappbackend.exceptions;

/**
 * @author {ANAS DR}
 **/
public class CustomerNotFoundException extends RuntimeException{

    public CustomerNotFoundException(String message) {
        super(message);
    }
}
