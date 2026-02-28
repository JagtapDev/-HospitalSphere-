package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.DiagnosisStatus;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisRequestDto;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisResponse;
import com.backend_journey.hospitalsphere.service.DiagnosisRequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diagnosis")
@RequiredArgsConstructor
public class DiagnosisRequestController {

    private final DiagnosisRequestService diagnosisRequestService;

    @PostMapping
    public ResponseEntity<DiagnosisResponse> create(@RequestBody DiagnosisRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(diagnosisRequestService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DiagnosisResponse>> getAll() {
        return ResponseEntity.ok(diagnosisRequestService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiagnosisResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(diagnosisRequestService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<DiagnosisResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(diagnosisRequestService.getByPatient(patientId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<DiagnosisResponse>> getByStatus(@PathVariable DiagnosisStatus status) {
        return ResponseEntity.ok(diagnosisRequestService.getByStatus(status));
    }

    @GetMapping("/visit/{visitId}")
    public ResponseEntity<List<DiagnosisResponse>> getByVisit(@PathVariable Long visitId) {
        return ResponseEntity.ok(diagnosisRequestService.getByVisit(visitId));
    }

    @GetMapping("/centre/{centreId}")
    public ResponseEntity<List<DiagnosisResponse>> getByCentre(@PathVariable Long centreId) {
        return ResponseEntity.ok(diagnosisRequestService.getByCentre(centreId));
    }

    // Update test result and mark completed
    @PatchMapping("/{id}/result")
    public ResponseEntity<DiagnosisResponse> updateResult(
            @PathVariable Long id,
            @RequestParam String result,
            @RequestParam(required = false) String reportFileUrl) {
        return ResponseEntity.ok(diagnosisRequestService.updateResult(id, result, reportFileUrl));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<DiagnosisResponse> updateStatus(@PathVariable Long id,
                                                          @RequestParam DiagnosisStatus status) {
        return ResponseEntity.ok(diagnosisRequestService.updateStatus(id, status));
    }
}