package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.requestDto.InsuranceRequest;
import com.backend_journey.hospitalsphere.responseDto.InsuranceResponse;
import com.backend_journey.hospitalsphere.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/insurance")
@RequiredArgsConstructor
public class InsuranceController {

    private final InsuranceService insuranceService;

    @PostMapping
    public ResponseEntity<InsuranceResponse> create(@RequestBody InsuranceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(insuranceService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<InsuranceResponse>> getAll() {
        return ResponseEntity.ok(insuranceService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(insuranceService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<InsuranceResponse> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(insuranceService.getByPatient(patientId));
    }

    @GetMapping("/expiring")
    public ResponseEntity<List<InsuranceResponse>> getExpiring() {
        return ResponseEntity.ok(insuranceService.getExpiringInsurance());
    }

    @PutMapping("/{id}")
    public ResponseEntity<InsuranceResponse> update(@PathVariable Long id,
                                                    @RequestBody InsuranceRequest request) {
        return ResponseEntity.ok(insuranceService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        insuranceService.delete(id);
        return ResponseEntity.ok("Insurance deleted successfully");
    }
}
