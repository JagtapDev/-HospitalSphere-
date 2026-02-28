package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class InsuranceResponse {
    private Long insuranceId;
    private Long patientId;
    private String patientName;
    private Boolean hasInsurance;
    private String insuranceName;
    private String insurancePolicyId;
    private String insuranceHolder;
    private String companyName;
    private BigDecimal amountCovered;
    private LocalDate validFrom;
    private LocalDate validUntil;
}
