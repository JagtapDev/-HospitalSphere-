package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.VisitType;
import com.backend_journey.hospitalsphere.requestDto.VisitRequest;
import com.backend_journey.hospitalsphere.responseDto.VisitResponse;

import java.util.List;

public interface VisitService {
    VisitResponse create(VisitRequest request);
    VisitResponse getById(Long id);
    List<VisitResponse> getAll();
    List<VisitResponse> getByPatient(Long patientId);
    List<VisitResponse> getOpenVisits();
    List<VisitResponse> getByType(VisitType visitType);
    VisitResponse closeVisit(Long id);
}
