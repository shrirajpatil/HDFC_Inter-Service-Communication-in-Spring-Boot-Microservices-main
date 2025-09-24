package com.example.demo.service;

import com.example.demo.dto.PaymentDTO;
import com.example.demo.model.Payment;
import com.example.demo.repo.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {
    @Autowired
    private PaymentRepo paymentRepo;

    @Override
    public PaymentDTO createPayment(PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        payment.setOrderId(paymentDTO.getOrderId());
        payment.setStatus(paymentDTO.getStatus());
        Payment saved = paymentRepo.save(payment);
        return new PaymentDTO(saved.getId(), saved.getOrderId(), saved.getStatus());
    }

    @Override
    public PaymentDTO getByOrderId(Long orderId) {
        return paymentRepo.findByOrderId(orderId)
                .map(p -> new PaymentDTO(p.getId(), p.getOrderId(), p.getStatus()))
                .orElse(null);
    }
}

