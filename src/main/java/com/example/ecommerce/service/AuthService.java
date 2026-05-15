package com.example.ecommerce.service;

import com.example.ecommerce.exception.CustomerExistsException;
import com.example.ecommerce.exception.CustomerNotFoundException;
import com.example.ecommerce.exception.InvalidCredentialsException;
import com.example.ecommerce.model.Customer;


public interface AuthService {
    Customer signup(Customer customer) throws CustomerExistsException;

    Customer login(String email, String password) throws InvalidCredentialsException;

    Customer getCustomerByEmail(String email) throws CustomerNotFoundException;
}
