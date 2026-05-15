package com.example.ecommerce.controller;

import com.example.ecommerce.exception.CustomerExistsException;
import com.example.ecommerce.exception.CustomerNotFoundException;
import com.example.ecommerce.exception.InvalidCredentialsException;
import com.example.ecommerce.model.Customer;
import com.example.ecommerce.model.LoginCredentials;
import com.example.ecommerce.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Customer customer) {
        try {
            Customer signedUpCustomer = authService.signup(customer);
            return ResponseEntity.status(HttpStatus.CREATED).body(signedUpCustomer);
        }catch (CustomerExistsException customerExistsException){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(customerExistsException.getMessage());
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginCredentials loginCredentials) {
        try {
            String email = loginCredentials.getEmail();
            String password = loginCredentials.getPassword();
            Customer AuthorizedCustomer = authService.login(email, password);
            return ResponseEntity.ok().body(AuthorizedCustomer);
        }catch (InvalidCredentialsException invalidCredentialsException){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(invalidCredentialsException.getMessage());
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    public Customer getCustomerByEmail(String email) throws CustomerNotFoundException {
        return authService.getCustomerByEmail(email);
    }
}
