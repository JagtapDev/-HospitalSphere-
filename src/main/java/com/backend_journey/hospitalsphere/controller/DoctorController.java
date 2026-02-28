package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import com.backend_journey.hospitalsphere.requestDto.DoctorRequest;
import com.backend_journey.hospitalsphere.responseDto.DoctorResponse;
import com.backend_journey.hospitalsphere.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    @PostMapping
    public ResponseEntity<DoctorResponse> create(@RequestBody DoctorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getAll() {
        return ResponseEntity.ok(doctorService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getById(id));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<List<DoctorResponse>> getByType(@PathVariable DoctorType type) {
        return ResponseEntity.ok(doctorService.getByType(type));
    }

    @GetMapping("/available")
    public ResponseEntity<List<DoctorResponse>> getAvailable() {
        return ResponseEntity.ok(doctorService.getAvailableDoctors());
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<DoctorResponse>> getByDepartment(@PathVariable Long departmentId) {
        return ResponseEntity.ok(doctorService.getByDepartment(departmentId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> update(@PathVariable Long id,
                                                 @RequestBody DoctorRequest request) {
        return ResponseEntity.ok(doctorService.update(id, request));
    }

    @PatchMapping("/{id}/availability")
    public ResponseEntity<DoctorResponse> updateAvailability(@PathVariable Long id,
                                                             @RequestParam Boolean available) {
        return ResponseEntity.ok(doctorService.updateAvailability(id, available));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.ok("Doctor deleted successfully");
    }
}