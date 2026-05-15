package com.example.ecommerce.model;



import com.example.ecommerce.enums.Gender;
import com.example.ecommerce.enums.Membership;
import com.example.ecommerce.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    private int id;
    private String name;
    private String email;
    private String password;
    private Long phoneNo;
    private int age;
    private Gender gender;
    private Status status;
    private Membership membershipType;
    private LocalDateTime createdOn;
    private LocalDateTime lastLoggedIn;
    private Address residentialAddress;
    private Address shippingAddress;

}