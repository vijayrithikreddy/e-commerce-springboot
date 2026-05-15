package com.example.ecommerce.service;

import com.example.ecommerce.dto.PaymentRequestDto;
import com.example.ecommerce.enums.PaymentStatus;
import com.example.ecommerce.model.Payment;

import java.util.List;

public interface PaymentService {

    Payment savePayment(PaymentRequestDto paymentRequestDto);

    List<Payment> getAllPayments();

    Payment getPaymentById(int id);

    Payment updatePayment(int id, Payment updatedPayment);

    String deletePayment(int id);
    Payment updatePaymentStatus(int id, PaymentStatus status);
}