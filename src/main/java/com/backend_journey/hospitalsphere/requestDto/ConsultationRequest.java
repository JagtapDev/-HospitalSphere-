package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.Decision;
import lombok.Data;

@Data
public class ConsultationRequest {
    private Long visitId;
    private Long patientId;
    private Long generalDoctorId;
    private Decision decision;          // MINOR or SERIOUS
    private String diagnosisNotes;
    private Long referredSpecialistId;  // null if MINOR
    private Long referredDeptId;        // null if MINOR
}
