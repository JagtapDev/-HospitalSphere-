package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SurgeryRequest {
    private Long visitId;
    private Long patientId;
    private Long consultationId;
    private Long diagnosisRequestId;    // nullable
    private Long performedById;
    private Long assistedById;          // nullable
    private Long departmentId;
    private Long bedAllotmentId;        // nullable
    private String surgeryType;
    private LocalDateTime surgeryDate;
    private Integer durationMinutes;
    private String operationTheatre;
}
