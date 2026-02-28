package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.BloodGroup;
import com.backend_journey.hospitalsphere.enumPack.PatientStatus;
import com.backend_journey.hospitalsphere.requestDto.PatientRequest;
import com.backend_journey.hospitalsphere.responseDto.PatientResponse;
import com.backend_journey.hospitalsphere.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientResponse> create(@RequestBody PatientRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(patientService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<PatientResponse>> getAll() {
        return ResponseEntity.ok(patientService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getById(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<PatientResponse>> getByStatus(@PathVariable PatientStatus status) {
        return ResponseEntity.ok(patientService.getByStatus(status));
    }

    @GetMapping("/blood-group/{bloodGroup}")
    public ResponseEntity<List<PatientResponse>> getByBloodGroup(@PathVariable BloodGroup bloodGroup) {
        return ResponseEntity.ok(patientService.getByBloodGroup(bloodGroup));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<PatientResponse>> getByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(patientService.getByDoctor(doctorId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponse> update(@PathVariable Long id,
                                                  @RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientService.update(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PatientResponse> updateStatus(@PathVariable Long id,
                                                        @RequestParam PatientStatus status) {
        return ResponseEntity.ok(patientService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        patientService.delete(id);
        return ResponseEntity.ok("Patient deleted successfully");
    }
}
