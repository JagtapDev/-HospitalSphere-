package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.PaymentMode;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {
    private Long billId;
    private BigDecimal amount;
    private PaymentMode paymentMode;    // CASH, CARD, UPI etc
    private String transactionReference;// nullable
}
