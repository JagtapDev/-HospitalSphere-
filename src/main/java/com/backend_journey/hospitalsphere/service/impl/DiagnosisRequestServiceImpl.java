package com.backend_journey.hospitalsphere.service.impl;


import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.DiagnosisStatus;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisRequestDto;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisResponse;
import com.backend_journey.hospitalsphere.service.DiagnosisRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

// DiagnosisRequestServiceImpl.java
@Service
@RequiredArgsConstructor
public class DiagnosisRequestServiceImpl implements DiagnosisRequestService {

    private final DiagnosisRequestRepository diagnosisRequestRepository;
    private final VisitRepository visitRepository;
    private final ConsultationRepository consultationRepository;
    private final PatientRepository patientRepository;
    private final DiagnosisCentreRepository diagnosisCentreRepository;
    private final DoctorRepository doctorRepository;
    private final StaffRepository staffRepository;

    @Override
    public DiagnosisResponse create(DiagnosisRequestDto request) {
        Visit visit = visitRepository.findById(request.getVisitId())
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + request.getVisitId()));

        Consultation consultation = consultationRepository.findById(request.getConsultationId())
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + request.getConsultationId()));

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        DiagnosisCentre centre = diagnosisCentreRepository.findById(request.getCentreId())
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found with id: " + request.getCentreId()));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + request.getDoctorId()));

        DiagnosisRequest diagnosisRequest = new DiagnosisRequest();
        diagnosisRequest.setVisit(visit);
        diagnosisRequest.setConsultation(consultation);
        diagnosisRequest.setPatient(patient);
        diagnosisRequest.setDiagnosisCentre(centre);
        diagnosisRequest.setDoctor(doctor);
        diagnosisRequest.setTestDate(request.getTestDate());
        diagnosisRequest.setStatus(DiagnosisStatus.PENDING);

        // technician is optional
        if (request.getTechnicianId() != null) {
            Staff technician = staffRepository.findById(request.getTechnicianId())
                    .orElseThrow(() -> new ResourceNotFoundException("Technician not found with id: " + request.getTechnicianId()));
            // make sure assigned staff is actually a technician
            if (technician.getRole() != StaffRole.TECHNICIAN) {
                throw new ResourceNotFoundException("Staff id " + request.getTechnicianId() + " is not a TECHNICIAN");
            }
            diagnosisRequest.setTechnician(technician);
        }

        return mapToResponse(diagnosisRequestRepository.save(diagnosisRequest));
    }

    @Override
    public DiagnosisResponse getById(Long id) {
        return mapToResponse(diagnosisRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis request not found with id: " + id)));
    }

    @Override
    public List<DiagnosisResponse> getAll() {
        return diagnosisRequestRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<DiagnosisResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return diagnosisRequestRepository.findByPatient(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<DiagnosisResponse> getByStatus(DiagnosisStatus status) {
        return diagnosisRequestRepository.findByStatus(status).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<DiagnosisResponse> getByVisit(Long visitId) {
        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + visitId));
        return diagnosisRequestRepository.findByVisit(visit).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<DiagnosisResponse> getByCentre(Long centreId) {
        DiagnosisCentre centre = diagnosisCentreRepository.findById(centreId)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found with id: " + centreId));
        return diagnosisRequestRepository.findByDiagnosisCentre(centre).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public DiagnosisResponse updateResult(Long id, String result, String reportFileUrl) {
        DiagnosisRequest diagnosisRequest = diagnosisRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis request not found with id: " + id));
        diagnosisRequest.setResult(result);
        diagnosisRequest.setReportFileUrl(reportFileUrl);
        diagnosisRequest.setStatus(DiagnosisStatus.COMPLETED);   // auto mark completed
        return mapToResponse(diagnosisRequestRepository.save(diagnosisRequest));
    }

    @Override
    public DiagnosisResponse updateStatus(Long id, DiagnosisStatus status) {
        DiagnosisRequest diagnosisRequest = diagnosisRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis request not found with id: " + id));
        diagnosisRequest.setStatus(status);
        return mapToResponse(diagnosisRequestRepository.save(diagnosisRequest));
    }

    private DiagnosisResponse mapToResponse(DiagnosisRequest dr) {
        DiagnosisResponse response = new DiagnosisResponse();
        response.setRequestId(dr.getRequestId());
        response.setPatientId(dr.getPatient().getPatientId());
        response.setPatientName(dr.getPatient().getFullName());
        response.setBloodGroup(dr.getPatient().getBloodGroup().name());
        response.setTestType(dr.getDiagnosisCentre().getCentreType().name());
        response.setCentreLocation(dr.getDiagnosisCentre().getLocation());
        response.setOrderedByDoctor(dr.getDoctor().getFullName());
        response.setTestDate(dr.getTestDate());
        response.setResult(dr.getResult());
        response.setReportFileUrl(dr.getReportFileUrl());
        response.setStatus(dr.getStatus().name());
        response.setCreatedAt(dr.getCreatedAt());

        // technician is optional
        if (dr.getTechnician() != null) {
            response.setTechnicianName(dr.getTechnician().getFullName());
            response.setTechnicianShift(dr.getTechnician().getShift().name());
        }
        return response;
    }
}