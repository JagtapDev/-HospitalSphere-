package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BillResponse {
    private Long billId;
    private Long patientId;
    private String patientName;
    private String patientStatus;
    private String visitType;
    private LocalDate visitDate;
    private BigDecimal totalAmount;
    private BigDecimal insuranceAmount;
    private BigDecimal totalPaid;
    private BigDecimal balanceDue;
    private String status;
    private Boolean hasInsurance;
    private String insuranceName;
    private String companyName;
    private String insurancePolicyId;
    private LocalDateTime billDate;
}
