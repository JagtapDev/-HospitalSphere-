package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.requestDto.BedAllotmentRequest;
import com.backend_journey.hospitalsphere.responseDto.BedAllotmentResponse;
import com.backend_journey.hospitalsphere.service.BedAllotmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bed-allotments")
@RequiredArgsConstructor
public class BedAllotmentController {

    private final BedAllotmentService bedAllotmentService;

    @PostMapping
    public ResponseEntity<BedAllotmentResponse> allot(@RequestBody BedAllotmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bedAllotmentService.allotBed(request));
    }

    @GetMapping
    public ResponseEntity<List<BedAllotmentResponse>> getAll() {
        return ResponseEntity.ok(bedAllotmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BedAllotmentResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bedAllotmentService.getById(id));
    }

    @GetMapping("/active")
    public ResponseEntity<List<BedAllotmentResponse>> getActive() {
        return ResponseEntity.ok(bedAllotmentService.getActiveAllotments());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<BedAllotmentResponse> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(bedAllotmentService.getActiveByPatient(patientId));
    }

    @PatchMapping("/{id}/release")
    public ResponseEntity<BedAllotmentResponse> release(@PathVariable Long id) {
        return ResponseEntity.ok(bedAllotmentService.releaseBed(id));
    }
}
