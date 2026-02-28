package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.requestDto.PaymentRequest;
import com.backend_journey.hospitalsphere.responseDto.PaymentResponse;
import com.backend_journey.hospitalsphere.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> makePayment(@RequestBody PaymentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.makePayment(request));
    }

    @GetMapping("/bill/{billId}")
    public ResponseEntity<List<PaymentResponse>> getByBill(@PathVariable Long billId) {
        return ResponseEntity.ok(paymentService.getByBill(billId));
    }
}
