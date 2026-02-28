package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.Decision;
import com.backend_journey.hospitalsphere.requestDto.ConsultationRequest;
import com.backend_journey.hospitalsphere.responseDto.ConsultationResponse;
import com.backend_journey.hospitalsphere.service.ConsultationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultations")
@RequiredArgsConstructor
public class ConsultationController {

    private final ConsultationService consultationService;

    @PostMapping
    public ResponseEntity<ConsultationResponse> create(@RequestBody ConsultationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consultationService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ConsultationResponse>> getAll() {
        return ResponseEntity.ok(consultationService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConsultationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(consultationService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ConsultationResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(consultationService.getByPatient(patientId));
    }

    @GetMapping("/decision/{decision}")
    public ResponseEntity<List<ConsultationResponse>> getByDecision(@PathVariable Decision decision) {
        return ResponseEntity.ok(consultationService.getByDecision(decision));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<ConsultationResponse>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(consultationService.getByDoctor(doctorId));
    }

    @GetMapping("/visit/{visitId}")
    public ResponseEntity<ConsultationResponse> getByVisit(@PathVariable Long visitId) {
        return ResponseEntity.ok(consultationService.getByVisit(visitId));
    }
}