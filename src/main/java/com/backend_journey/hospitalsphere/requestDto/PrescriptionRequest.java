package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

@Data
public class PrescriptionRequest {
    private Long visitId;
    private Long consultationId;
    private Long patientId;
    private Long doctorId;
    private String medicineName;
    private String dosage;
    private String frequency;
    private Integer durationDays;
    private String notes;
}
