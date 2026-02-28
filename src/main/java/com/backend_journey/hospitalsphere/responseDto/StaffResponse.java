package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class StaffResponse {
    private Long staffId;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private String shift;
    private String departmentName;      // null for technician
    private String assignedCentre;      // null for non-technician
    private LocalDate joiningDate;
    private BigDecimal salary;
}
