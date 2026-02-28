package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BedAllotmentResponse {
    private Long allotmentId;
    private Long patientId;
    private String patientName;
    private Long bedId;
    private String bedNumber;
    private String bedType;
    private String ward;
    private LocalDateTime allottedOn;
    private LocalDateTime releasedOn;
    private Boolean isActive;
}
