package com.example.demo.service;

import com.example.demo.dto.PaymentDTO;

public interface PaymentService {
    PaymentDTO createPayment(PaymentDTO paymentDTO);
    PaymentDTO getByOrderId(Long orderId);
}

