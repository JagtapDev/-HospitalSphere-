package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.requestDto.InsuranceRequest;
import com.backend_journey.hospitalsphere.responseDto.InsuranceResponse;

import java.util.List;

public interface InsuranceService {
    InsuranceResponse create(InsuranceRequest request);
    InsuranceResponse getById(Long id);
    InsuranceResponse getByPatient(Long patientId);
    List<InsuranceResponse> getAll();
    List<InsuranceResponse> getByHasInsurance(Boolean hasInsurance);
    List<InsuranceResponse> getExpiringInsurance();
    InsuranceResponse update(Long id, InsuranceRequest request);
    void delete(Long id);
}
