package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.AppointmentStatus;
import com.backend_journey.hospitalsphere.requestDto.AppointmentRequest;
import com.backend_journey.hospitalsphere.responseDto.AppointmentResponse;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentService {
    AppointmentResponse create(AppointmentRequest request);
    AppointmentResponse getById(Long id);
    List<AppointmentResponse> getAll();
    List<AppointmentResponse> getByPatient(Long patientId);
    List<AppointmentResponse> getByDoctor(Long doctorId);
    List<AppointmentResponse> getByStatus(AppointmentStatus status);
    List<AppointmentResponse> getTodaysAppointments();
    List<AppointmentResponse> getByDateRange(LocalDate start, LocalDate end);
    AppointmentResponse updateStatus(Long id, AppointmentStatus status);
    void cancel(Long id);
}
