package com.backend_journey.hospitalsphere.service;


import com.backend_journey.hospitalsphere.enumPack.Decision;
import com.backend_journey.hospitalsphere.requestDto.ConsultationRequest;
import com.backend_journey.hospitalsphere.responseDto.ConsultationResponse;

import java.util.List;

public interface ConsultationService {
    ConsultationResponse create(ConsultationRequest request);
    ConsultationResponse getById(Long id);
    ConsultationResponse getByVisit(Long visitId);
    List<ConsultationResponse> getAll();
    List<ConsultationResponse> getByPatient(Long patientId);
    List<ConsultationResponse> getByDecision(Decision decision);
    List<ConsultationResponse> getByDoctor(Long doctorId);
}
