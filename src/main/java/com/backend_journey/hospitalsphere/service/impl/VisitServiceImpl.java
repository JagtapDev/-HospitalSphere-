package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Appointment;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.entity.Visit;
import com.backend_journey.hospitalsphere.enumPack.VisitStatus;
import com.backend_journey.hospitalsphere.enumPack.VisitType;
import com.backend_journey.hospitalsphere.repo.AppointmentRepository;
import com.backend_journey.hospitalsphere.repo.DoctorRepository;
import com.backend_journey.hospitalsphere.repo.PatientRepository;
import com.backend_journey.hospitalsphere.repo.VisitRepository;
import com.backend_journey.hospitalsphere.requestDto.VisitRequest;
import com.backend_journey.hospitalsphere.responseDto.VisitResponse;
import com.backend_journey.hospitalsphere.service.VisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VisitServiceImpl implements VisitService {

    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    @Override
    public VisitResponse create(VisitRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new  ResourceNotFoundException("Doctor not found"));

        Visit visit = new Visit();
        visit.setPatient(patient);
        visit.setDoctor(doctor);
        visit.setVisitType(request.getVisitType());
        visit.setVisitDate(request.getVisitDate());
        visit.setStatus(VisitStatus.OPEN);

        // appointment is optional (null for emergency)
        if (request.getAppointmentId() != null) {
            Appointment appointment = appointmentRepository.findById(Math.toIntExact(request.getAppointmentId()))
                    .orElseThrow(() -> new  ResourceNotFoundException("Appointment not found"));
            visit.setAppointment(appointment);
        }

        return mapToResponse(visitRepository.save(visit));
    }

    @Override
    public VisitResponse getById(Long id) {
        return mapToResponse(visitRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Visit not found with id: " + id)));
    }

    @Override
    public List<VisitResponse> getAll() {
        return visitRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<VisitResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new  ResourceNotFoundException("Patient not found"));
        return visitRepository.findPatientHistory(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<VisitResponse> getOpenVisits() {
        return visitRepository.findAllOpenVisits().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<VisitResponse> getByType(VisitType visitType) {
        return visitRepository.findByVisitType(visitType).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public VisitResponse closeVisit(Long id) {
        Visit visit = visitRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Visit not found with id: " + id));
        visit.setStatus(VisitStatus.CLOSED);
        return mapToResponse(visitRepository.save(visit));
    }

    private VisitResponse mapToResponse(Visit v) {
        VisitResponse response = new VisitResponse();
        response.setVisitId(v.getVisitId());
        response.setPatientId(v.getPatient().getPatientId());
        response.setPatientName(v.getPatient().getFullName());
        response.setPatientStatus(v.getPatient().getStatus().name());
        response.setDoctorId(v.getDoctor().getDoctorId());
        response.setDoctorName(v.getDoctor().getFullName());
        response.setVisitType(v.getVisitType().name());
        response.setVisitDate(v.getVisitDate());
        response.setStatus(v.getStatus().name());
        if (v.getAppointment() != null) {
            response.setAppointmentId(v.getAppointment().getAppointmentId());
            response.setAppointmentDate(v.getAppointment().getAppointmentDate());
            response.setAppointmentTime(v.getAppointment().getAppointmentTime());
        }
        response.setCreatedAt(v.getCreatedAt());
        return response;
    }
}