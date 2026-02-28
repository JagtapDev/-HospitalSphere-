package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class VisitResponse {
    private Long visitId;
    private Long patientId;
    private String patientName;
    private String patientStatus;
    private Long doctorId;
    private String doctorName;
    private Long appointmentId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private String visitType;
    private LocalDate visitDate;
    private String status;
    private LocalDateTime createdAt;
}
