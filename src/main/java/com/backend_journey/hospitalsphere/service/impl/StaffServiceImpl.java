package com.backend_journey.hospitalsphere.service.impl;


import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.entity.DiagnosisCentre;
import com.backend_journey.hospitalsphere.entity.Staff;
import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import com.backend_journey.hospitalsphere.repo.DepartmentRepository;
import com.backend_journey.hospitalsphere.repo.DiagnosisCentreRepository;
import com.backend_journey.hospitalsphere.repo.StaffRepository;
import com.backend_journey.hospitalsphere.requestDto.StaffRequest;
import com.backend_journey.hospitalsphere.responseDto.StaffResponse;
import com.backend_journey.hospitalsphere.service.StaffService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// StaffServiceImpl.java
@Service
@RequiredArgsConstructor
public class StaffServiceImpl implements StaffService {

    private final StaffRepository staffRepository;
    private final DepartmentRepository departmentRepository;
    private final DiagnosisCentreRepository diagnosisCentreRepository;

    @Override
    public StaffResponse create(StaffRequest request) {
        if (staffRepository.existsByEmail(request.getEmail())) {
            throw new ResourceNotFoundException("Staff already exists with email: " + request.getEmail());
        }

        Staff staff = new Staff();
        staff.setFullName(request.getFullName());
        staff.setEmail(request.getEmail());
        staff.setPhone(request.getPhone());
        staff.setRole(request.getRole());
        staff.setShift(request.getShift());
        staff.setJoiningDate(request.getJoiningDate());
        staff.setSalary(request.getSalary());

        // department is optional (technicians don't have department)
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + request.getDepartmentId()));
            staff.setDepartment(department);
        }

        // centre is optional (only technicians have centre)
        if (request.getCentreId() != null) {
            DiagnosisCentre centre = diagnosisCentreRepository.findById(request.getCentreId())
                    .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found with id: " + request.getCentreId()));
            staff.setDiagnosisCentre(centre);
        }

        // validation — technician must have centre
        if (request.getRole() == StaffRole.TECHNICIAN && request.getCentreId() == null) {
            throw new ResourceNotFoundException("Technician must be assigned to a diagnosis centre");
        }

        return mapToResponse(staffRepository.save(staff));
    }

    @Override
    public StaffResponse getById(Long id) {
        return mapToResponse(staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + id)));
    }

    @Override
    public List<StaffResponse> getAll() {
        return staffRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<StaffResponse> getByRole(StaffRole role) {
        return staffRepository.findByRole(role).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<StaffResponse> getByShift(Shift shift) {
        return staffRepository.findByShift(shift).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<StaffResponse> getByDepartment(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));
        return staffRepository.findByDepartment(department).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<StaffResponse> getTechnicians() {
        return staffRepository.findAllTechnicians().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public StaffResponse update(Long id, StaffRequest request) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found with id: " + id));

        staff.setFullName(request.getFullName());
        staff.setPhone(request.getPhone());
        staff.setRole(request.getRole());
        staff.setShift(request.getShift());
        staff.setSalary(request.getSalary());

        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            staff.setDepartment(department);
        }

        if (request.getCentreId() != null) {
            DiagnosisCentre centre = diagnosisCentreRepository.findById(request.getCentreId())
                    .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found"));
            staff.setDiagnosisCentre(centre);
        }

        return mapToResponse(staffRepository.save(staff));
    }

    @Override
    public void delete(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new ResourceNotFoundException("Staff not found with id: " + id);
        }
        staffRepository.deleteById(id);
    }

    private StaffResponse mapToResponse(Staff s) {
        StaffResponse response = new StaffResponse();
        response.setStaffId(s.getStaffId());
        response.setFullName(s.getFullName());
        response.setEmail(s.getEmail());
        response.setPhone(s.getPhone());
        response.setRole(s.getRole().name());
        response.setShift(s.getShift().name());
        response.setJoiningDate(s.getJoiningDate());
        response.setSalary(s.getSalary());
        response.setDepartmentName(s.getDepartment() != null
                ? s.getDepartment().getName().name() : null);
        response.setAssignedCentre(s.getDiagnosisCentre() != null
                ? s.getDiagnosisCentre().getCentreType().name() : null);
        return response;
    }
}
