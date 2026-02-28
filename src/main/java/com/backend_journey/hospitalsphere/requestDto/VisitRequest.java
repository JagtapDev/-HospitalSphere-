package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.VisitType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class VisitRequest {
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;         // null for emergency
    private VisitType visitType;        // OPD, IPD, EMERGENCY
    private LocalDate visitDate;
}
