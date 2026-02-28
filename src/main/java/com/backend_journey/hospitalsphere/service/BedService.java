package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.BedType;
import com.backend_journey.hospitalsphere.requestDto.BedRequest;
import com.backend_journey.hospitalsphere.responseDto.BedResponse;

import java.util.List;

// BedService.java
public interface BedService {
    BedResponse create(BedRequest request);
    BedResponse getById(Long id);
    List<BedResponse> getAll();
    List<BedResponse> getAvailableBeds();
    List<BedResponse> getByType(BedType bedType);
    List<BedResponse> getAvailableByType(BedType bedType);
    BedResponse update(Long id, BedRequest request);
    BedResponse markOccupied(Long id);
    BedResponse markAvailable(Long id);
    void delete(Long id);
}
