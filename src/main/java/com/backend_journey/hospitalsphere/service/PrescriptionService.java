package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.requestDto.PrescriptionRequest;
import com.backend_journey.hospitalsphere.responseDto.PrescriptionResponse;

import java.util.List;

public interface PrescriptionService {
    PrescriptionResponse create(PrescriptionRequest request);
    PrescriptionResponse getById(Long id);
    List<PrescriptionResponse> getAll();
    List<PrescriptionResponse> getByPatient(Long patientId);
    List<PrescriptionResponse> getByVisit(Long visitId);
    List<PrescriptionResponse> getByConsultation(Long consultationId);
    void delete(Long id);
}