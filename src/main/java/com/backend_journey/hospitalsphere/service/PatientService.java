package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.BloodGroup;
import com.backend_journey.hospitalsphere.enumPack.PatientStatus;
import com.backend_journey.hospitalsphere.requestDto.PatientRequest;
import com.backend_journey.hospitalsphere.responseDto.PatientResponse;

import java.util.List;

public interface PatientService {
    PatientResponse create(PatientRequest request);
    PatientResponse getById(Long id);
    List<PatientResponse> getAll();
    List<PatientResponse> getByStatus(PatientStatus status);
    List<PatientResponse> getByBloodGroup(BloodGroup bloodGroup);
    List<PatientResponse> getByDoctor(Long doctorId);
    PatientResponse update(Long id, PatientRequest request);
    PatientResponse updateStatus(Long id, PatientStatus status);
    void delete(Long id);
}
