package com.example.ecommerce.exception;

public class CustomerExistsException extends Exception {
    public CustomerExistsException(String message) {
        super(message);
    }
}
