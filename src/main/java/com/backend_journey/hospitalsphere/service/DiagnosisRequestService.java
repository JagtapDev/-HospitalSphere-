package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.DiagnosisStatus;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisRequestDto;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisResponse;

import java.util.List;

public interface DiagnosisRequestService {
    DiagnosisResponse create(DiagnosisRequestDto request);
    DiagnosisResponse getById(Long id);
    List<DiagnosisResponse> getAll();
    List<DiagnosisResponse> getByPatient(Long patientId);
    List<DiagnosisResponse> getByStatus(DiagnosisStatus status);
    List<DiagnosisResponse> getByVisit(Long visitId);
    List<DiagnosisResponse> getByCentre(Long centreId);
    DiagnosisResponse updateResult(Long id, String result, String reportFileUrl);
    DiagnosisResponse updateStatus(Long id, DiagnosisStatus status);
}