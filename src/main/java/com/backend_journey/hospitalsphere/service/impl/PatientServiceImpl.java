package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.enumPack.BloodGroup;
import com.backend_journey.hospitalsphere.enumPack.PatientStatus;
import com.backend_journey.hospitalsphere.repo.DoctorRepository;
import com.backend_journey.hospitalsphere.repo.PatientRepository;
import com.backend_journey.hospitalsphere.requestDto.PatientRequest;
import com.backend_journey.hospitalsphere.responseDto.PatientResponse;
import com.backend_journey.hospitalsphere.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public PatientResponse create(PatientRequest request) {
        if (patientRepository.existsByEmail(request.getEmail())) {
            throw new ResourceNotFoundException("Patient already exists with email: " + request.getEmail());
        }
        Doctor doctor = doctorRepository.findById(request.getAssignedDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Patient patient = new Patient();
        patient.setFullName(request.getFullName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());
        patient.setBloodGroup(request.getBloodGroup());
        patient.setAddress(request.getAddress());
        patient.setReason(request.getReason());
        patient.setStatus(request.getStatus() != null ? request.getStatus() : PatientStatus.OUTPATIENT);
        patient.setAssignedDoctor(doctor);

        return mapToResponse(patientRepository.save(patient));
    }

    @Override
    public PatientResponse getById(Long id) {
        return mapToResponse(patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id)));
    }

    @Override
    public List<PatientResponse> getAll() {
        return patientRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PatientResponse> getByStatus(PatientStatus status) {
        return patientRepository.findByStatus(status).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PatientResponse> getByBloodGroup(BloodGroup bloodGroup) {
        return patientRepository.findByBloodGroup(bloodGroup).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PatientResponse> getByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));
        return patientRepository.findByAssignedDoctor(doctor).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public PatientResponse update(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        patient.setFullName(request.getFullName());
        patient.setPhone(request.getPhone());
        patient.setAddress(request.getAddress());
        patient.setReason(request.getReason());
        return mapToResponse(patientRepository.save(patient));
    }

    @Override
    public PatientResponse updateStatus(Long id, PatientStatus status) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + id));
        patient.setStatus(status);
        return mapToResponse(patientRepository.save(patient));
    }

    @Override
    public void delete(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Patient not found with id: " + id);
        }
        patientRepository.deleteById(id);
    }

    private PatientResponse mapToResponse(Patient p) {
        PatientResponse response = new PatientResponse();
        response.setPatientId(p.getPatientId());
        response.setFullName(p.getFullName());
        response.setEmail(p.getEmail());
        response.setPhone(p.getPhone());
        response.setDateOfBirth(p.getDateOfBirth());
        response.setGender(p.getGender().name());
        response.setBloodGroup(p.getBloodGroup().name());
        response.setAddress(p.getAddress());
        response.setReason(p.getReason());
        response.setStatus(p.getStatus().name());
        response.setAssignedDoctorName(p.getAssignedDoctor() != null ? p.getAssignedDoctor().getFullName() : null);
        response.setDoctorType(p.getAssignedDoctor() != null ? p.getAssignedDoctor().getDoctorType().name() : null);
        response.setCreatedAt(p.getCreatedAt());
        response.setUpdatedAt(p.getUpdatedAt());
        return response;
    }
}
