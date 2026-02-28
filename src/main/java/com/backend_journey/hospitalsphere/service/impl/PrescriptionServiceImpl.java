package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.Decision;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.requestDto.PrescriptionRequest;
import com.backend_journey.hospitalsphere.responseDto.PrescriptionResponse;
import com.backend_journey.hospitalsphere.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final VisitRepository visitRepository;
    private final ConsultationRepository consultationRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public PrescriptionResponse create(PrescriptionRequest request) {
        Visit visit = visitRepository.findById(request.getVisitId())
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + request.getVisitId()));

        Consultation consultation = consultationRepository.findById(request.getConsultationId())
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + request.getConsultationId()));

        // prescription only allowed for MINOR cases
        if (consultation.getDecision() == Decision.SERIOUS) {
            throw new ResourceNotFoundException("Prescription is only for MINOR cases. SERIOUS cases go to specialist.");
        }

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + request.getDoctorId()));

        Prescription prescription = new Prescription();
        prescription.setVisit(visit);
        prescription.setConsultation(consultation);
        prescription.setPatient(patient);
        prescription.setDoctor(doctor);
        prescription.setMedicineName(request.getMedicineName());
        prescription.setDosage(request.getDosage());
        prescription.setFrequency(request.getFrequency());
        prescription.setDurationDays(request.getDurationDays());
        prescription.setNotes(request.getNotes());

        return mapToResponse(prescriptionRepository.save(prescription));
    }

    @Override
    public PrescriptionResponse getById(Long id) {
        return mapToResponse(prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found with id: " + id)));
    }

    @Override
    public List<PrescriptionResponse> getAll() {
        return prescriptionRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        return prescriptionRepository.findPatientMedicineHistory(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionResponse> getByVisit(Long visitId) {
        Visit visit = visitRepository.findById(visitId)
                .orElseThrow(() -> new ResourceNotFoundException("Visit not found with id: " + visitId));
        return prescriptionRepository.findByVisit(visit).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<PrescriptionResponse> getByConsultation(Long consultationId) {
        Consultation consultation = consultationRepository.findById(consultationId)
                .orElseThrow(() -> new ResourceNotFoundException("Consultation not found with id: " + consultationId));
        return prescriptionRepository.findByConsultation(consultation).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!prescriptionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Prescription not found with id: " + id);
        }
        prescriptionRepository.deleteById(id);
    }

    private PrescriptionResponse mapToResponse(Prescription p) {
        PrescriptionResponse response = new PrescriptionResponse();
        response.setPrescriptionId(p.getPrescriptionId());
        response.setPatientId(p.getPatient().getPatientId());
        response.setPatientName(p.getPatient().getFullName());
        response.setDoctorName(p.getDoctor().getFullName());
        response.setMedicineName(p.getMedicineName());
        response.setDosage(p.getDosage());
        response.setFrequency(p.getFrequency());
        response.setDurationDays(p.getDurationDays());
        response.setNotes(p.getNotes());
        response.setCreatedAt(p.getCreatedAt());
        return response;
    }
}