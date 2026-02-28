package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PatientResponse {
    private Long patientId;
    private String fullName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private String gender;
    private String bloodGroup;
    private String address;
    private String reason;
    private String status;
    private String assignedDoctorName;  // name only
    private String doctorType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
