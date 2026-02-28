package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.BedType;
import lombok.Data;

@Data
public class BedRequest {
    private String bedNumber;
    private BedType bedType;
    private String ward;
    private Boolean isOccupied;
}
