package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DiagnosisResponse {
    private Long requestId;
    private Long patientId;
    private String patientName;
    private String bloodGroup;
    private String testType;            // MRI, CT_SCAN etc
    private String centreLocation;
    private String orderedByDoctor;
    private String technicianName;
    private String technicianShift;
    private LocalDateTime testDate;
    private String result;
    private String reportFileUrl;
    private String status;              // PENDING, IN_PROGRESS, COMPLETED
    private LocalDateTime createdAt;
}
