package com.example.ecommerce.controller;

import com.example.ecommerce.enums.Membership;
import com.example.ecommerce.exception.CustomerExistsException;
import com.example.ecommerce.exception.CustomerNotFoundException;
import com.example.ecommerce.model.Customer;
import com.example.ecommerce.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.lang.runtime.ExactConversionsSupport;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @GetMapping("/")
    public ResponseEntity<?> getAllCustomers() {
        try {
            return ResponseEntity.ok(customerService.getAllCustomers());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable int id)  {
        try {
            return ResponseEntity.ok(customerService.getCustomerById(id));
        } catch (CustomerNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @PostMapping("/")
    public ResponseEntity<?> addCustomer(@RequestBody Customer customer) {
        try {
            return ResponseEntity.ok(customerService.addCustomer(customer));
        } catch (CustomerExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable int id,@RequestBody Customer customer) {
        try {
            return ResponseEntity.ok(customerService.updateCustomer(customer));
        } catch (CustomerNotFoundException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity deleteCustomer(@PathVariable int id) {
        try{
        return ResponseEntity.ok(customerService.deleteCustomer(id));
    }catch (CustomerNotFoundException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }
    }
    @GetMapping("/Active")
    public ResponseEntity<?> getActiveCustomers() {
        return ResponseEntity.ok(customerService.getActiveCustomers());
    }
    @GetMapping("/membership")
    public ResponseEntity<?> getCustomersByMembership(@RequestParam Membership membership) {
        return ResponseEntity.ok(customerService.getCustomersByMembership(membership));
    }
    @GetMapping("/age")
    public ResponseEntity<?> getCustomersGreaterThan(@RequestParam int age) {
        return ResponseEntity.ok(customerService.getCustomersGreaterThan(age));
    }
    @GetMapping("/Names")
    public ResponseEntity<List<String>> getCustomerNames() {
        return ResponseEntity.ok(customerService.getCustomerNames());
    }
    @GetMapping("/ActiveCount")
    public ResponseEntity<Integer> getActiveCustomersCount() {
        return ResponseEntity.ok(customerService.getActiveCustomersCount());
    }
    @GetMapping("/active/check")
    public ResponseEntity<?> isAllCustomersActive() {
        return ResponseEntity.ok(customerService.isAllCustomersActive());
    }
    @GetMapping("/first")
    public ResponseEntity<?> getFirstCustomer() throws CustomerNotFoundException {
        try {
            return ResponseEntity.ok(customerService.getFirstCustomer());
        } catch (CustomerNotFoundException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/memberships")
    public ResponseEntity<?> getUniqueMembership() {
        return ResponseEntity.ok(customerService.getUniqueMembership());
    }

    @GetMapping("/oldest")
    public ResponseEntity<?> getOldestCustomers(@RequestParam int n) {
        return ResponseEntity.ok(customerService.getOldestCustomers(n));
    }

    @GetMapping("/sort/age")
    public ResponseEntity<?> sortCustomerByAge() {
        return ResponseEntity.ok(customerService.sortCustomerByAge());
    }

    @GetMapping("/sort/name")
    public ResponseEntity<?> sortCustomersByName() {
        return ResponseEntity.ok(customerService.sortCustomersByName());
    }

    @GetMapping("/average-age")
    public ResponseEntity<?> getAverageAge() {
        return ResponseEntity.ok(customerService.getAverageAge());
    }

    @GetMapping("/membership/count")
    public ResponseEntity<?> getTotalCustomersForEachMembershipType() {
        return ResponseEntity.ok(customerService.getTotalCustomersForEachMembershipType());
    }
}