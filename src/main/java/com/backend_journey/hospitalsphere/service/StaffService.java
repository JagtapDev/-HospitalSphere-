package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import com.backend_journey.hospitalsphere.requestDto.StaffRequest;
import com.backend_journey.hospitalsphere.responseDto.StaffResponse;

import java.util.List;

// StaffService.java
public interface StaffService {
    StaffResponse create(StaffRequest request);
    StaffResponse getById(Long id);
    List<StaffResponse> getAll();
    List<StaffResponse> getByRole(StaffRole role);
    List<StaffResponse> getByShift(Shift shift);
    List<StaffResponse> getByDepartment(Long departmentId);
    List<StaffResponse> getTechnicians();
    StaffResponse update(Long id, StaffRequest request);
    void delete(Long id);
}
