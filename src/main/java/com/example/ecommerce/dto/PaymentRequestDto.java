package com.example.ecommerce.dto;

import com.example.ecommerce.enums.PaymentMode;
import lombok.Data;

@Data
public class PaymentRequestDto {

    private PaymentMode mode;
}