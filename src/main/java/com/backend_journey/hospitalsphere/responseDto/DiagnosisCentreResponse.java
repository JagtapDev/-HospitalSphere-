package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DiagnosisCentreResponse {
    private Long centreId;
    private String centreType;
    private String location;
    private String contact;
    private LocalDateTime createdAt;
}
