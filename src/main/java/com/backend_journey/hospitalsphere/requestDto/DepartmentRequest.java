package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.DepartmentName;
import lombok.Data;

@Data
public class DepartmentRequest {
    private DepartmentName name;        // CARDIOLOGY, NEUROLOGY etc
    private String description;
    private Boolean isActive;
}
