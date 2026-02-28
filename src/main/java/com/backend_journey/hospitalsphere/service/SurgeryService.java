package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.SurgeryOutcome;
import com.backend_journey.hospitalsphere.requestDto.SurgeryRequest;
import com.backend_journey.hospitalsphere.responseDto.SurgeryResponse;

import java.util.List;

public interface SurgeryService {
    SurgeryResponse create(SurgeryRequest request);
    SurgeryResponse getById(Long id);
    List<SurgeryResponse> getAll();
    List<SurgeryResponse> getByPatient(Long patientId);
    List<SurgeryResponse> getByOutcome(SurgeryOutcome outcome);
    List<SurgeryResponse> getOngoingSurgeries();
    List<SurgeryResponse> getByDoctor(Long doctorId);
    SurgeryResponse updateOutcome(Long id, SurgeryOutcome outcome, String postOpNotes);
}