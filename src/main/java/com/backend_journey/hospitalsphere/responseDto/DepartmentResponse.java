package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DepartmentResponse {
    private Long departmentId;
    private String name;
    private String description;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
