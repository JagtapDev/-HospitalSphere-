package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class StaffRequest {
    private String fullName;
    private String email;
    private String phone;
    private StaffRole role;
    private Shift shift;
    private Long departmentId;          // null for technician
    private Long centreId;              // null for non-technician
    private LocalDate joiningDate;
    private BigDecimal salary;
}
