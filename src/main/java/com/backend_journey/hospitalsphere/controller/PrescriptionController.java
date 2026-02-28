package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.requestDto.PrescriptionRequest;
import com.backend_journey.hospitalsphere.responseDto.PrescriptionResponse;
import com.backend_journey.hospitalsphere.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    @PostMapping
    public ResponseEntity<PrescriptionResponse> create(@RequestBody PrescriptionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(prescriptionService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<PrescriptionResponse>> getAll() {
        return ResponseEntity.ok(prescriptionService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<PrescriptionResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(prescriptionService.getByPatient(patientId));
    }

    @GetMapping("/visit/{visitId}")
    public ResponseEntity<List<PrescriptionResponse>> getByVisit(@PathVariable Long visitId) {
        return ResponseEntity.ok(prescriptionService.getByVisit(visitId));
    }

    @GetMapping("/consultation/{consultationId}")
    public ResponseEntity<List<PrescriptionResponse>> getByConsultation(@PathVariable Long consultationId) {
        return ResponseEntity.ok(prescriptionService.getByConsultation(consultationId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        prescriptionService.delete(id);
        return ResponseEntity.ok("Prescription deleted successfully");
    }
}