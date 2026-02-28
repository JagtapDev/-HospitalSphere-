package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Appointment;
import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.enumPack.AppointmentStatus;
import com.backend_journey.hospitalsphere.repo.AppointmentRepository;
import com.backend_journey.hospitalsphere.repo.DepartmentRepository;
import com.backend_journey.hospitalsphere.repo.DoctorRepository;
import com.backend_journey.hospitalsphere.repo.PatientRepository;
import com.backend_journey.hospitalsphere.requestDto.AppointmentRequest;
import com.backend_journey.hospitalsphere.responseDto.AppointmentResponse;
import com.backend_journey.hospitalsphere.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    @Override
    public AppointmentResponse create(AppointmentRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new  ResourceNotFoundException("Doctor not found"));
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new  ResourceNotFoundException("Department not found"));

        // Check slot conflict
        if (appointmentRepository.existsConflict(doctor, request.getAppointmentDate(), request.getAppointmentTime())) {
            throw new  ResourceNotFoundException("Doctor already has appointment at this time slot");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDepartment(department);
        appointment.setAppointmentDate(request.getAppointmentDate());
        appointment.setAppointmentTime(request.getAppointmentTime());
        appointment.setReason(request.getReason());
        appointment.setNotes(request.getNotes());
        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return mapToResponse(appointmentRepository.save(appointment));
    }


    @Override
    public AppointmentResponse getById(Long id) {
        return mapToResponse(appointmentRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new  ResourceNotFoundException("Appointment not found with id: " + id)));
    }

    @Override
    public List<AppointmentResponse> getAll() {
        return appointmentRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new  ResourceNotFoundException("Patient not found"));
        return appointmentRepository.findByPatient(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new  ResourceNotFoundException("Doctor not found"));
        return appointmentRepository.findByDoctor(doctor).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getTodaysAppointments() {
        return appointmentRepository.findTodaysAppointments().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AppointmentResponse> getByDateRange(LocalDate start, LocalDate end) {
        return appointmentRepository.findByDateRange(start, end).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public AppointmentResponse updateStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new  ResourceNotFoundException("Appointment not found with id: " + id));
        appointment.setStatus(status);
        return mapToResponse(appointmentRepository.save(appointment));
    }

    @Override
    public void cancel(Long id) {
        Appointment appointment = appointmentRepository.findById(Math.toIntExact(id))
                .orElseThrow(() -> new  ResourceNotFoundException("Appointment not found with id: " + id));
        appointment.setStatus(AppointmentStatus.CANCELLED);
        appointmentRepository.save(appointment);
    }

    private AppointmentResponse mapToResponse(Appointment a) {
        AppointmentResponse response = new AppointmentResponse();
        response.setAppointmentId(a.getAppointmentId());
        response.setPatientId(a.getPatient().getPatientId());
        response.setPatientName(a.getPatient().getFullName());
        response.setDoctorId(a.getDoctor().getDoctorId());
        response.setDoctorName(a.getDoctor().getFullName());
        response.setDoctorType(a.getDoctor().getDoctorType().name());
        response.setDepartmentName(a.getDepartment().getName().name());
        response.setAppointmentDate(a.getAppointmentDate());
        response.setAppointmentTime(a.getAppointmentTime());
        response.setReason(a.getReason());
        response.setNotes(a.getNotes());
        response.setStatus(a.getStatus().name());
        response.setCreatedAt(a.getCreatedAt());
        return response;
    }
}
