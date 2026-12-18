package com.payment.service.service;

import java.util.List;

import com.payment.service.dto.PaymentRequestDTO;
import com.payment.service.dto.PaymentResponseDTO;

public interface IPaymentService {

    PaymentResponseDTO processPayment(String paymentId, String accountId, String paymentMethod, double amount);
    
    PaymentResponseDTO createPayment(PaymentRequestDTO paymentResponseDTO);

    PaymentResponseDTO getPaymentById(String paymentId);

    List<PaymentResponseDTO> getAllPayments(String accountId);
}
