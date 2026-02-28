package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BillRequest {
    private Long visitId;
    private Long patientId;
    private Long insuranceId;           // nullable
    private BigDecimal totalAmount;
    private BigDecimal insuranceAmount;
}
