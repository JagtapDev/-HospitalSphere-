package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.CentreType;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisCentreRequest;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisCentreResponse;
import com.backend_journey.hospitalsphere.service.DiagnosisCentreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diagnosis-centres")
@RequiredArgsConstructor
public class DiagnosisCentreController {

    private final DiagnosisCentreService diagnosisCentreService;

    @PostMapping
    public ResponseEntity<DiagnosisCentreResponse> create(@RequestBody DiagnosisCentreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(diagnosisCentreService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<DiagnosisCentreResponse>> getAll() {
        return ResponseEntity.ok(diagnosisCentreService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiagnosisCentreResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(diagnosisCentreService.getById(id));
    }

    @GetMapping("/type/{centreType}")
    public ResponseEntity<DiagnosisCentreResponse> getByType(@PathVariable CentreType centreType) {
        return ResponseEntity.ok(diagnosisCentreService.getByType(centreType));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DiagnosisCentreResponse> update(@PathVariable Long id,
                                                          @RequestBody DiagnosisCentreRequest request) {
        return ResponseEntity.ok(diagnosisCentreService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        diagnosisCentreService.delete(id);
        return ResponseEntity.ok("Diagnosis centre deleted successfully");
    }
}