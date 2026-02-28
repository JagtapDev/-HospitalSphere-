package com.backend_journey.hospitalsphere.service.impl;


import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.Decision;
import com.backend_journey.hospitalsphere.enumPack.SurgeryOutcome;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.requestDto.SurgeryRequest;
import com.backend_journey.hospitalsphere.responseDto.SurgeryResponse;
import com.backend_journey.hospitalsphere.service.SurgeryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SurgeryServiceImpl implements SurgeryService {

    private final SurgeryRepository surgeryRepository;
    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final ConsultationRepository consultationRepository;
    private final DiagnosisRequestRepository diagnosisRequestRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final BedAllotmentRepository bedAllotmentRepository;

    @Override
    public SurgeryResponse create(SurgeryRequest request) {
        Visit visit = visitRepository.findById(request.getVisitId())
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + request.getVisitId()));

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        Consultation consultation = consultationRepository.findById(request.getConsultationId())
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + request.getConsultationId()));

        // surgery only for SERIOUS cases
        if (consultation.getDecision() != Decision.SERIOUS) {
            throw new ResourceNotFoundException("Surgery can only be performed for SERIOUS cases");
        }

        Doctor performedBy = doctorRepository.findById(request.getPerformedById())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + request.getPerformedById()));

        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + request.getDepartmentId()));

        Surgery surgery = new Surgery();
        surgery.setVisit(visit);
        surgery.setPatient(patient);
        surgery.setConsultation(consultation);
        surgery.setPerformedBy(performedBy);
        surgery.setDepartment(department);
        surgery.setSurgeryType(request.getSurgeryType());
        surgery.setSurgeryDate(request.getSurgeryDate());
        surgery.setDurationMinutes(request.getDurationMinutes());
        surgery.setOperationTheatre(request.getOperationTheatre());
        surgery.setOutcome(SurgeryOutcome.IN_PROGRESS);

        // assisted by is optional
        if (request.getAssistedById() != null) {
            Doctor assistedBy = doctorRepository.findById(request.getAssistedById())
                    .orElseThrow(() -> new ResourceNotFoundException("Assisting doctor not found with id: " + request.getAssistedById()));
            surgery.setAssistedBy(assistedBy);
        }

        // diagnosis request is optional
        if (request.getDiagnosisRequestId() != null) {
            DiagnosisRequest diagnosisRequest = diagnosisRequestRepository.findById(request.getDiagnosisRequestId())
                    .orElseThrow(() -> new ResourceNotFoundException("Diagnosis request not found"));
            surgery.setDiagnosisRequest(diagnosisRequest);
        }

        // bed allotment is optional
        if (request.getBedAllotmentId() != null) {
            BedAllotment bedAllotment = bedAllotmentRepository.findById(request.getBedAllotmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Bed allotment not found"));
            surgery.setBedAllotment(bedAllotment);
        }

        return mapToResponse(surgeryRepository.save(surgery));
    }

    @Override
    public SurgeryResponse getById(Long id) {
        return mapToResponse(surgeryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Surgery not found with id: " + id)));
    }

    @Override
    public List<SurgeryResponse> getAll() {
        return surgeryRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<SurgeryResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return surgeryRepository.findByPatient(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<SurgeryResponse> getByOutcome(SurgeryOutcome outcome) {
        return surgeryRepository.findByOutcome(outcome).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<SurgeryResponse> getOngoingSurgeries() {
        return surgeryRepository.findOngoingSurgeries().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<SurgeryResponse> getByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + doctorId));
        return surgeryRepository.findByPerformedBy(doctor).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public SurgeryResponse updateOutcome(Long id, SurgeryOutcome outcome, String postOpNotes) {
        Surgery surgery = surgeryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Surgery not found with id: " + id));
        surgery.setOutcome(outcome);
        if (postOpNotes != null) {
            surgery.setPostOpNotes(postOpNotes);
        }
        return mapToResponse(surgeryRepository.save(surgery));
    }

    private SurgeryResponse mapToResponse(Surgery s) {
        SurgeryResponse response = new SurgeryResponse();
        response.setSurgeryId(s.getSurgeryId());
        response.setPatientId(s.getPatient().getPatientId());
        response.setPatientName(s.getPatient().getFullName());
        response.setBloodGroup(s.getPatient().getBloodGroup().name());
        response.setPatientStatus(s.getPatient().getStatus().name());
        response.setSurgeryType(s.getSurgeryType());
        response.setSurgeryDate(s.getSurgeryDate());
        response.setDurationMinutes(s.getDurationMinutes());
        response.setOperationTheatre(s.getOperationTheatre());
        response.setOutcome(s.getOutcome().name());
        response.setPostOpNotes(s.getPostOpNotes());
        response.setPerformedByName(s.getPerformedBy().getFullName());
        response.setDepartmentName(s.getDepartment().getName().name());

        // optional fields
        if (s.getAssistedBy() != null) {
            response.setAssistedByName(s.getAssistedBy().getFullName());
        }
        if (s.getBedAllotment() != null && s.getBedAllotment().getBed() != null) {
            response.setBedNumber(s.getBedAllotment().getBed().getBedNumber());
            response.setBedType(s.getBedAllotment().getBed().getBedType().name());
        }
        if (s.getDiagnosisRequest() != null) {
            response.setDiagnosisResult(s.getDiagnosisRequest().getResult());
            response.setDiagnosisTestType(s.getDiagnosisRequest().getDiagnosisCentre().getCentreType().name());
        }
        return response;
    }
}
