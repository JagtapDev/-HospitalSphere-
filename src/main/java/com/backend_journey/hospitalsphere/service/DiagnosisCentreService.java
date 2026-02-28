package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.CentreType;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisCentreRequest;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisCentreResponse;

import java.util.List;

// DiagnosisCentreService.java
public interface DiagnosisCentreService {
    DiagnosisCentreResponse create(DiagnosisCentreRequest request);
    DiagnosisCentreResponse getById(Long id);
    DiagnosisCentreResponse getByType(CentreType centreType);
    List<DiagnosisCentreResponse> getAll();
    DiagnosisCentreResponse update(Long id, DiagnosisCentreRequest request);
    void delete(Long id);
}
