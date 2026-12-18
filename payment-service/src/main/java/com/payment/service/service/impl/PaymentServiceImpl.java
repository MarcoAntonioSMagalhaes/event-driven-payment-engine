package com.payment.service.service.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.payment.service.dto.PaymentRequestDTO;
import com.payment.service.dto.PaymentResponseDTO;
import com.payment.service.repository.AccountRepository;
import com.payment.service.repository.PaymentRepository;
import com.payment.service.service.IPaymentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PaymentServiceImpl implements IPaymentService {

    private final PaymentRepository paymentRepository;
    private final AccountRepository accountRepository;

    @Override
    public PaymentResponseDTO processPayment(String paymentId, String accountId, String paymentMethod, double amount) {
        // Implement the logic to process the payment
        return null;
    }

    @Override
    public PaymentResponseDTO createPayment(PaymentRequestDTO paymentRequestDTO) {
        if (accountRepository.existsById(UUID.fromString(paymentRequestDTO.getAccountId()))) {
            if (paymentRepository.existsByIdempotencyKey(paymentRequestDTO.getIdempotencyKey())) {
                return paymentRepository.findByIdempotencyKey(paymentRequestDTO.getIdempotencyKey())
                        .map(payment -> new PaymentResponseDTO(payment.getId(), payment.getDescription(),
                                payment.getAmount(), payment.getTax(), payment.getTotalAmount(),
                                payment.getPaymentMethod(), payment.getIdempotencyKey(), payment.getStatus()))
                        .orElse(null);
            } else {
                var payment = new com.payment.service.model.Payment(paymentRequestDTO);
                paymentRepository.save(payment);
                return new PaymentResponseDTO(payment);
            }
        }
        return null;
    }

    @Override
    public PaymentResponseDTO getPaymentById(String paymentId) {
        return paymentRepository.findById(UUID.fromString(paymentId))
                .map(payment -> new PaymentResponseDTO(payment.getId(), payment.getDescription(), payment.getAmount(),
                        payment.getTax(), payment.getTotalAmount(), payment.getPaymentMethod(),
                        payment.getIdempotencyKey(), payment.getStatus()))
                .orElse(null);
    }

    @Override
    public List<PaymentResponseDTO> getAllPayments(String accountId) {
        return paymentRepository.findByAccountId(UUID.fromString(accountId)).stream()
                .map(payment -> new PaymentResponseDTO(payment))
                .toList();
    }
    
}
