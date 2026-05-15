package com.example.ecommerce.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    @Column(name = "max_retail_price")
    private double maxRetailPrice;
    @Column(name = "discount_percentage")
    private float discountPercentage;
    @Column(name = "is_available")
    private boolean isAvailable;
    private String company;
    private String category;
    @Column(name = "manufactured_year")
    private int manufacturedYear;

}
