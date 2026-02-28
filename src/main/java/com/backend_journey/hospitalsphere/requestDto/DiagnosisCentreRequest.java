package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.CentreType;
import lombok.Data;

@Data
public class DiagnosisCentreRequest {
    private CentreType centreType;
    private String location;
    private String contact;
}
