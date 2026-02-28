package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class DoctorRequest {
    private String fullName;
    private String email;
    private String phone;
    private DoctorType doctorType;
    private String specialization;
    private String qualification;
    private Integer experienceYears;
    private Long departmentId;          // just ID, not full object
    private Boolean available;
    private LocalDate joiningDate;
    private BigDecimal salary;
}
