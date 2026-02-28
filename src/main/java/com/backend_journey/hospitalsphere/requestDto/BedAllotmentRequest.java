package com.backend_journey.hospitalsphere.requestDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BedAllotmentRequest {
    private Long patientId;
    private Long bedId;
    private LocalDateTime allottedOn;
}
