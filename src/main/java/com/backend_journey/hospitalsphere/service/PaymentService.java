package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.requestDto.PaymentRequest;
import com.backend_journey.hospitalsphere.responseDto.PaymentResponse;

import java.util.List;

// PaymentService.java
public interface PaymentService {
    PaymentResponse makePayment(PaymentRequest request);
    List<PaymentResponse> getByBill(Long billId);
}
