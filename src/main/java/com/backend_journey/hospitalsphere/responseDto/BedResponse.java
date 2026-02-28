package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

@Data
public class BedResponse {
    private Long bedId;
    private String bedNumber;
    private String bedType;
    private String ward;
    private Boolean isOccupied;
}
