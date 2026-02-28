package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DiagnosisRequestDto {
    private Long visitId;
    private Long consultationId;
    private Long patientId;
    private Long centreId;
    private Long doctorId;
    private Long technicianId;          // nullable
    private LocalDateTime testDate;
}
