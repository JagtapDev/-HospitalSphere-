package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.SurgeryOutcome;
import com.backend_journey.hospitalsphere.requestDto.SurgeryRequest;
import com.backend_journey.hospitalsphere.responseDto.SurgeryResponse;
import com.backend_journey.hospitalsphere.service.SurgeryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/surgeries")
@RequiredArgsConstructor
public class SurgeryController {

    private final SurgeryService surgeryService;

    @PostMapping
    public ResponseEntity<SurgeryResponse> create(@RequestBody SurgeryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(surgeryService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<SurgeryResponse>> getAll() {
        return ResponseEntity.ok(surgeryService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SurgeryResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(surgeryService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<SurgeryResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(surgeryService.getByPatient(patientId));
    }

    @GetMapping("/outcome/{outcome}")
    public ResponseEntity<List<SurgeryResponse>> getByOutcome(@PathVariable SurgeryOutcome outcome) {
        return ResponseEntity.ok(surgeryService.getByOutcome(outcome));
    }

    @GetMapping("/ongoing")
    public ResponseEntity<List<SurgeryResponse>> getOngoing() {
        return ResponseEntity.ok(surgeryService.getOngoingSurgeries());
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<SurgeryResponse>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(surgeryService.getByDoctor(doctorId));
    }

    @PatchMapping("/{id}/outcome")
    public ResponseEntity<SurgeryResponse> updateOutcome(@PathVariable Long id,
                                                         @RequestParam SurgeryOutcome outcome,
                                                         @RequestParam(required = false) String postOpNotes) {
        return ResponseEntity.ok(surgeryService.updateOutcome(id, outcome, postOpNotes));
    }
}
