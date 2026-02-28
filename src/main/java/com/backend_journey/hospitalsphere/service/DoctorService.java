package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import com.backend_journey.hospitalsphere.requestDto.DoctorRequest;
import com.backend_journey.hospitalsphere.responseDto.DoctorResponse;

import java.util.List;

public interface DoctorService {
    DoctorResponse create(DoctorRequest request);
    DoctorResponse getById(Long id);
    List<DoctorResponse> getAll();
    List<DoctorResponse> getByType(DoctorType doctorType);
    List<DoctorResponse> getAvailableDoctors();
    List<DoctorResponse> getByDepartment(Long departmentId);
    DoctorResponse update(Long id, DoctorRequest request);
    DoctorResponse updateAvailability(Long id, Boolean available);
    void delete(Long id);
}
