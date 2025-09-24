package com.example.demo.controller;

import com.example.demo.dto.PaymentDTO;
import com.example.demo.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentDTO> createPayment(@RequestBody PaymentDTO paymentDTO) {
        PaymentDTO saved = paymentService.createPayment(paymentDTO);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<PaymentDTO> getPaymentByOrderId(@PathVariable Long orderId) {
        PaymentDTO payment = paymentService.getByOrderId(orderId);
        if (payment == null) {
            // Return a DTO with status NOT_FOUND as per assignment
            PaymentDTO notFound = new PaymentDTO(null, orderId, "NOT_FOUND");
            return new ResponseEntity<>(notFound, HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(payment);
    }
}

