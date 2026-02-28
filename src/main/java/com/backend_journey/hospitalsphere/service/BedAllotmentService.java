package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.requestDto.BedAllotmentRequest;
import com.backend_journey.hospitalsphere.responseDto.BedAllotmentResponse;

import java.util.List;

// BedAllotmentService.java
public interface BedAllotmentService {
    BedAllotmentResponse allotBed(BedAllotmentRequest request);
    BedAllotmentResponse getById(Long id);
    List<BedAllotmentResponse> getAll();
    List<BedAllotmentResponse> getActiveAllotments();
    BedAllotmentResponse getActiveByPatient(Long patientId);
    BedAllotmentResponse releaseBed(Long id);
}