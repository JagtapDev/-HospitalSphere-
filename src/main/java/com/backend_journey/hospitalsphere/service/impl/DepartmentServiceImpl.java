package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.repo.DepartmentRepository;
import com.backend_journey.hospitalsphere.requestDto.DepartmentRequest;
import com.backend_journey.hospitalsphere.responseDto.DepartmentResponse;
import com.backend_journey.hospitalsphere.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public DepartmentResponse create(DepartmentRequest request) {
        if (departmentRepository.existsByName(request.getName())) {
            throw new ResourceNotFoundException("Department already exists");
        }
        Department department = new Department();
        department.setName(request.getName());
        department.setDescription(request.getDescription());
        department.setIsActive(true);
        Department saved = departmentRepository.save(department);
        return mapToResponse(saved);
    }

    @Override
    public DepartmentResponse getById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return mapToResponse(department);
    }

    @Override
    public List<DepartmentResponse> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<DepartmentResponse> getActiveDepartments() {
        return departmentRepository.findByIsActive(true)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DepartmentResponse update(Long id, DepartmentRequest request) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        department.setDescription(request.getDescription());
        department.setIsActive(request.getIsActive());
        Department updated = departmentRepository.save(department);
        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Department not found with id: " + id);
        }
        departmentRepository.deleteById(id);
    }

    // private mapper
    private DepartmentResponse mapToResponse(Department d) {
        DepartmentResponse response = new DepartmentResponse();
        response.setDepartmentId(d.getDepartmentId());
        response.setName(d.getName().name());
        response.setDescription(d.getDescription());
        response.setIsActive(d.getIsActive());
        response.setCreatedAt(d.getCreatedAt());
        return response;
    }
}
