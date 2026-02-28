package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.requestDto.DepartmentRequest;
import com.backend_journey.hospitalsphere.responseDto.DepartmentResponse;

import java.util.List;

public interface DepartmentService {
    DepartmentResponse create(DepartmentRequest request);
    DepartmentResponse getById(Long id);
    List<DepartmentResponse> getAll();
    List<DepartmentResponse> getActiveDepartments();
    DepartmentResponse update(Long id, DepartmentRequest request);
    void delete(Long id);
}
