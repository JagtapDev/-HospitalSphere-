package com.backend_journey.hospitalsphere.responseDto;

import com.backend_journey.hospitalsphere.enumPack.Decision;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ConsultationResponse {
    private Long consultationId;
    private Long visitId;
    private String visitType;
    private Long patientId;
    private String patientName;
    private String generalDoctorName;
    private String decision;
    private String diagnosisNotes;
    private String specialistName;      // null if MINOR
    private String specialistType;
    private String referredDepartment;  // null if MINOR
    private LocalDateTime createdAt;
}
