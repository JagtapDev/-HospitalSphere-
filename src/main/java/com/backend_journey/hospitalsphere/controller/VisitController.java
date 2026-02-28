package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.VisitType;
import com.backend_journey.hospitalsphere.requestDto.VisitRequest;
import com.backend_journey.hospitalsphere.responseDto.VisitResponse;
import com.backend_journey.hospitalsphere.service.VisitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    @PostMapping
    public ResponseEntity<VisitResponse> create(@RequestBody VisitRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(visitService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<VisitResponse>> getAll() {
        return ResponseEntity.ok(visitService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VisitResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(visitService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<VisitResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(visitService.getByPatient(patientId));
    }

    @GetMapping("/open")
    public ResponseEntity<List<VisitResponse>> getOpenVisits() {
        return ResponseEntity.ok(visitService.getOpenVisits());
    }

    @GetMapping("/type/{visitType}")
    public ResponseEntity<List<VisitResponse>> getByType(@PathVariable VisitType visitType) {
        return ResponseEntity.ok(visitService.getByType(visitType));
    }

    @PatchMapping("/{id}/close")
    public ResponseEntity<VisitResponse> closeVisit(@PathVariable Long id) {
        return ResponseEntity.ok(visitService.closeVisit(id));
    }
}
