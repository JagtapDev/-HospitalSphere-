package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PrescriptionResponse {
    private Long prescriptionId;
    private Long patientId;
    private String patientName;
    private String doctorName;
    private String medicineName;
    private String dosage;
    private String frequency;
    private Integer durationDays;
    private String notes;
    private LocalDateTime createdAt;
}
