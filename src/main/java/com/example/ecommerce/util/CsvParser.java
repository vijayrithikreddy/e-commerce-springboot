package com.example.ecommerce.util;


import com.example.ecommerce.enums.*;
import com.example.ecommerce.model.*;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Component
public class CsvParser {
    public List<Product> getProductsFromCsv() throws IOException {
        List<Product> products = new ArrayList<>();
        InputStream is = getClass()
                         .getClassLoader()
                         .getResourceAsStream("products.csv");
         if (is == null)
             System.out.println("products.csv file is not found");

        try(BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
            return br.lines()
                    .skip(1)
                    .map(this::parseProduct)
                    .collect(Collectors.toList());

    }}
    public Product parseProduct(String line) {
        String[] split = line.split(",");

        try{
            return Product.builder()
                    .name(split[0].trim())
                    .maxRetailPrice(Double.parseDouble(split[1].trim()))
                    .discountPercentage(Float.parseFloat(split[2].trim()))
                    .isAvailable(Boolean.parseBoolean(split[3].trim()))
                    .company(split[4].trim())
                    .category(split[5].trim())
                    .manufacturedYear(Integer.parseInt(split[6].trim()))
                    .build();
    }catch (Exception e){
            throw new RuntimeException("Error parsing row: " + line, e);
        }}

    public List<Customer> getCustomersFromCsv() throws IOException {
        List<Customer> customers = new ArrayList<>();

        InputStream is = getClass()
                         .getClassLoader()
                         .getResourceAsStream("customers.csv");
        if (is == null)
            System.out.println("customers.csv was not found");

        try(BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
            return br.lines()
                    .skip(1)
                     .map(this::parseCustomer)
                    .collect(Collectors.toList());
        }
    }
    public Customer parseCustomer(String line) {
        String[] split = line.split(",");
        try{
            return Customer.builder()
                    .id(Integer.parseInt(split[0]))
                    .name(split[1])
                    .email(split[2])
                    .password(split[3])
                    .phoneNo(Long.parseLong(split[4]))
                    .age(Integer.parseInt(split[5]))
                    .gender(Gender.valueOf(split[6].toUpperCase()))
                    .status(Status.valueOf(split[7].toUpperCase()))
                    .membershipType(Membership.valueOf(split[8].toUpperCase()))
                    .createdOn(LocalDateTime.parse(split[9]))
                    .lastLoggedIn(LocalDateTime.parse(split[10]))
                    .residentialAddress(parseAddress(split[11]))
                    .shippingAddress(parseAddress(split[12]))
                    .build();
    } catch (Exception e){
            throw new RuntimeException("Error parsing row: " + line, e);
        }
    }
    public Address parseAddress(String address){
        String[] split = address.split(":");

        return Address.builder()
                .houseNo(split[0].trim())
                .streetName(split[1].trim())
                .area(split[2].trim())
                .city(split[3].trim())
                .pincode(Integer.parseInt(split[4].trim()))
                .build();
    }
    // ================= PAYMENT METHODS =================

    public List<Payment> getPaymentsFromCsv() throws IOException {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("payments.csv");

        if (is == null)
            System.out.println("payments.csv file was not found");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {

            return br.lines()
                    .skip(1)
                    .map(this::parsePayment)
                    .collect(Collectors.toList());
        }
    }

    public Payment parsePayment(String line) {

        String[] split = line.split(",");

        try {

            return Payment.builder()
                    .transactionId(split[0].trim())
                    .mode(PaymentMode.valueOf(split[1].trim().toUpperCase()))
                    .status(PaymentStatus.valueOf(split[2].trim().toUpperCase()))
                    .date(LocalDate.parse(split[3].trim()))
                    .build();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error parsing payment row : " + line, e
            );
        }
    }
    // ================= ORDER METHODS =================

    public List<Order> getOrdersFromCsv() throws IOException {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("orders.csv");

        if (is == null)
            System.out.println("orders.csv file was not found");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {

            return br.lines()
                    .skip(1)
                    .map(this::parseOrder)
                    .collect(Collectors.toList());
        }
    }

    public Order parseOrder(String line) {

        String[] split = line.split(",");

        try {

            return Order.builder()
                    .orderId(Integer.parseInt(split[0].trim()))
                    .amount(Double.parseDouble(split[1].trim()))
                    .orderedDate(LocalDate.parse(split[2].trim()))
                    .status(OrderStatus.valueOf(split[3].trim().toUpperCase()))
                    .build();

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error parsing order row : " + line, e
            );
        }
    }
}
