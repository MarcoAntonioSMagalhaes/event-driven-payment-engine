package com.payment.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.payment.service.dto.PaymentRequestDTO;
import com.payment.service.dto.PaymentResponseDTO;
import com.payment.service.service.IPaymentService;

import jakarta.annotation.PostConstruct;

@RestController("/payments")
public class PaymentController {

    private IPaymentService paymentService;

    public PaymentController(IPaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostConstruct
    public PaymentResponseDTO createPayment(@RequestBody PaymentRequestDTO paymentRequestDTO) {
        return paymentService.createPayment(paymentRequestDTO);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponseDTO getPaymentById(@PathVariable String paymentId) {
        return paymentService.getPaymentById(paymentId);
    }

    @GetMapping("/all")
    public java.util.List<PaymentResponseDTO> getAllPayments(@RequestParam String accountId) {
        return paymentService.getAllPayments(accountId);
    }

    @PatchMapping("/{paymentId}/process")
    public PaymentResponseDTO processPayment(
        @PathVariable String paymentId, 
        @RequestParam String accountId, 
        @RequestParam String paymentMethod, 
        @RequestParam double amount) {
        return paymentService.processPayment(paymentId, accountId, paymentMethod, amount);
    }
    
}
