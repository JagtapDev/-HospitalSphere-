package com.backend_journey.hospitalsphere.service.impl;


import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.Decision;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.requestDto.ConsultationRequest;
import com.backend_journey.hospitalsphere.responseDto.ConsultationResponse;
import com.backend_journey.hospitalsphere.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ConsultationServiceImpl implements ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public ConsultationResponse create(ConsultationRequest request) {
        Visit visit = visitRepository.findById(request.getVisitId())
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + request.getVisitId()));

        // one visit can have only one consultation
        if (consultationRepository.findByVisit(visit).isPresent()) {
            throw new ResourceNotFoundException("Consultation already exists for visit id: " + request.getVisitId());
        }

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        Doctor generalDoctor = doctorRepository.findById(request.getGeneralDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + request.getGeneralDoctorId()));

        Consultation consultation = new Consultation();
        consultation.setVisit(visit);
        consultation.setPatient(patient);
        consultation.setGeneralDoctor(generalDoctor);
        consultation.setDecision(request.getDecision());
        consultation.setDiagnosisNotes(request.getDiagnosisNotes());

        // if SERIOUS then specialist and department are required
        if (request.getDecision() == Decision.SERIOUS) {
            if (request.getReferredSpecialistId() == null) {
                throw new ResourceNotFoundException("Specialist is required for SERIOUS decision");
            }
            if (request.getReferredDeptId() == null) {
                throw new ResourceNotFoundException("Department is required for SERIOUS decision");
            }
            Doctor specialist = doctorRepository.findById(request.getReferredSpecialistId())
                    .orElseThrow(() -> new ResourceNotFoundException("Specialist not found with id: " + request.getReferredSpecialistId()));
            Department department = departmentRepository.findById(request.getReferredDeptId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + request.getReferredDeptId()));
            consultation.setReferredSpecialist(specialist);
            consultation.setReferredDepartment(department);
        }

        return mapToResponse(consultationRepository.save(consultation));
    }

    @Override
    public ConsultationResponse getById(Long id) {
        return mapToResponse(consultationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + id)));
    }

    @Override
    public ConsultationResponse getByVisit(Long visitId) {
        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + visitId));
        Consultation consultation = consultationRepository.findByVisit(visit)
                .orElseThrow(() -> new ResourceNotFoundException("No consultation found for visit id: " + visitId));
        return mapToResponse(consultation);
    }

    @Override
    public List<ConsultationResponse> getAll() {
        return consultationRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<ConsultationResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return consultationRepository.findByPatient(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<ConsultationResponse> getByDecision(Decision decision) {
        return consultationRepository.findByDecision(decision).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<ConsultationResponse> getByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));
        return consultationRepository.findByGeneralDoctor(doctor).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    private ConsultationResponse mapToResponse(Consultation c) {
        ConsultationResponse response = new ConsultationResponse();
        response.setConsultationId(c.getConsultationId());
        response.setVisitId(c.getVisit().getVisitId());
        response.setVisitType(c.getVisit().getVisitType().name());
        response.setPatientId(c.getPatient().getPatientId());
        response.setPatientName(c.getPatient().getFullName());
        response.setGeneralDoctorName(c.getGeneralDoctor().getFullName());
        response.setDecision(c.getDecision().name());
        response.setDiagnosisNotes(c.getDiagnosisNotes());
        response.setCreatedAt(c.getCreatedAt());

        // only set specialist fields if SERIOUS
        if (c.getReferredSpecialist() != null) {
            response.setSpecialistName(c.getReferredSpecialist().getFullName());
            response.setSpecialistType(c.getReferredSpecialist().getSpecialization());
        }
        if (c.getReferredDepartment() != null) {
            response.setReferredDepartment(c.getReferredDepartment().getName().name());
        }
        return response;
    }
}
