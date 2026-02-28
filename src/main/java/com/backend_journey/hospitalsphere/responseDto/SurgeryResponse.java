package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SurgeryResponse {
    private Long surgeryId;
    private Long patientId;
    private String patientName;
    private String bloodGroup;
    private String patientStatus;
    private String surgeryType;
    private LocalDateTime surgeryDate;
    private Integer durationMinutes;
    private String operationTheatre;
    private String outcome;
    private String postOpNotes;
    private String performedByName;
    private String assistedByName;
    private String departmentName;
    private String bedNumber;
    private String bedType;
    private String diagnosisResult;     // what test showed
    private String diagnosisTestType;
}
