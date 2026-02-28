package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class DoctorResponse {
    private Long doctorId;
    private String fullName;
    private String email;
    private String phone;
    private String doctorType;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private String departmentName;      // name, not full object
    private Boolean available;
    private LocalDate joiningDate;
    private LocalDateTime createdAt;
}
