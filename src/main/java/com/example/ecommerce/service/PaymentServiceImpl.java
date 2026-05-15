package com.example.ecommerce.service;

import com.example.ecommerce.dto.PaymentRequestDto;
import com.example.ecommerce.enums.PaymentStatus;
import com.example.ecommerce.exception.PaymentAlreadyExistsException;
import com.example.ecommerce.exception.PaymentNotFoundException;
import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PaymentServiceImpl  implements PaymentService{

    private final PaymentRepository paymentRepository;

    // Constructor Injection
    public PaymentServiceImpl(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Create Payment
    @Override
    public Payment savePayment(PaymentRequestDto paymentRequestDto) {

        Payment payment = new Payment();

        payment.setMode(paymentRequestDto.getMode());

        String transactionId = "TXN-" +
                LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        payment.setTransactionId(transactionId);
        payment.setStatus(PaymentStatus.PENDING);
        payment.setPaymentDate(LocalDateTime.now());

        return paymentRepository.save(payment);
    }

    // Get All Payments

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get Payment By Id

    @Override
    public Payment getPaymentById(int id) throws PaymentNotFoundException {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id : " + id));
    }

    // Update Payment

    @Override
    public Payment updatePayment(int id, Payment updatedPayment) throws PaymentNotFoundException {

        Payment existingPayment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id : " + id));

        existingPayment.setMode(updatedPayment.getMode());
        existingPayment.setStatus(updatedPayment.getStatus());
        return paymentRepository.save(existingPayment);
    }
    @Override
    public Payment updatePaymentStatus(int id, PaymentStatus status) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException("Payment not found with id : " + id));

        payment.setStatus(status);

        return paymentRepository.save(payment);
    }

    // Delete Payment

    @Override
    public String deletePayment(int id) throws PaymentNotFoundException {

        if (!paymentRepository.existsById(id)) {
            throw new PaymentNotFoundException("Payment not found with id : " + id);
        }

        paymentRepository.deleteById(id);

        return "Payment Deleted Successfully";
    }
}