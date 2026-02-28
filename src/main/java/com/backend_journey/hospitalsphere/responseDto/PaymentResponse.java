package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    private Long paymentId;
    private Long billId;
    private String patientName;
    private BigDecimal amount;
    private String paymentMode;
    private String transactionReference;
    private LocalDateTime paidAt;
}
