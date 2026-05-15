package com.example.ecommerce.service;

import com.example.ecommerce.exception.CustomerExistsException;
import com.example.ecommerce.exception.CustomerNotFoundException;
import com.example.ecommerce.exception.InvalidCredentialsException;
import com.example.ecommerce.model.Customer;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
public class AuthServiceImpl implements AuthService{
    CustomerService customerService;
    public AuthServiceImpl(CustomerService customerService) {
        this.customerService = customerService;
    }
    @Override
    public Customer signup(Customer customer) throws CustomerExistsException{

        if (customerService.exists(customer.getEmail())) {
            throw new CustomerExistsException(
                    "Customer already exists with email: " + customer.getEmail());
        }

        return customerService.save(customer);
    }
    @Override
    public Customer login(String email, String password) throws InvalidCredentialsException {

        try {
            Customer customer = customerService.getByEmail(email);

            if (password == null || !customer.getPassword().equals(password)) {
                throw new InvalidCredentialsException("Invalid email or password");
            }

            customer.setLastLoggedIn(LocalDateTime.now());
            return customer;

        } catch (CustomerNotFoundException e) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
    }
    @Override
    public Customer getCustomerByEmail(String email) throws CustomerNotFoundException {
        return customerService.getByEmail(email);
    }


}
