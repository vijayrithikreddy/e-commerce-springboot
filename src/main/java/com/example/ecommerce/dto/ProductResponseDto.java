package com.example.ecommerce.dto;

import com.example.ecommerce.model.Product;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SecondaryRow;

@Data
@Getter
@Setter
public class ProductResponseDto {

    int id;
    String name;
    double maxRetailPrice;
    String company;

    public ProductResponseDto(int id, String name, double maxRetailPrice, String company) {

        this.id = id;
        this.name = name;
        this.maxRetailPrice = maxRetailPrice;
        this.company = company;
    }

    public static ProductResponseDto convertToDto(Product product) {

        return new ProductResponseDto(
                product.getId(),
                product.getName(),
                product.getMaxRetailPrice(),
                product.getCompany()
        );
    }
}