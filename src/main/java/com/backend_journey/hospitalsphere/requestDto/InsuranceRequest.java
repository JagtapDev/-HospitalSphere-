package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class InsuranceRequest {
    private Long patientId;
    private Boolean hasInsurance;
    private String insuranceName;
    private String insurancePolicyId;
    private String insuranceHolder;
    private String companyName;
    private BigDecimal amountCovered;
    private LocalDate validFrom;
    private LocalDate validUntil;
}
