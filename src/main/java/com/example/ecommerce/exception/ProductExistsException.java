package com.example.ecommerce.exception;

public class ProductExistsException extends Exception{
    public ProductExistsException(String message) {
        super(message);
    }
}
