package com.example.ecommerce.repository;

import com.example.ecommerce.model.Customer;
import org.springframework.stereotype.Repository;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CustomerRepository {
    private final List<Customer> customers;


    public CustomerRepository() throws IOException{
        this.customers = new ArrayList<>();
    }

    public List<Customer> getAll() {
        return customers;
    }

    public Optional<Customer> getCustomerById(int id) {
        return customers.stream()
                .filter(customer -> customer.getId() == id)
                .findFirst();
    }
    public Optional<Customer> findById(int id) {
        return customers.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }


    public Customer save(Customer customer) {
        this.customers.add(customer);
        return customer;
    }

    public Customer update(int id, Customer updatedCustomer) {
        customers.replaceAll(c -> c.getId() == id ? updatedCustomer : c);
        return updatedCustomer;
    }
    public Optional<Customer> findByEmail(String email) {
        return customers.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
    public boolean exists(String email) {
        return customers.stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(email));
    }

    public boolean delete(int id) {
        return customers.removeIf(c -> c.getId() == id);
    }
    public int size(){
        return customers.size();
    }
    public boolean delete(Customer customer){
        return customers.removeIf(c -> c.getId() == customer.getId());
    }
}

