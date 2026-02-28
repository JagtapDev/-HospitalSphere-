package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.BedType;
import com.backend_journey.hospitalsphere.requestDto.BedRequest;
import com.backend_journey.hospitalsphere.responseDto.BedResponse;
import com.backend_journey.hospitalsphere.service.BedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beds")
@RequiredArgsConstructor
public class BedController {

    private final BedService bedService;

    @PostMapping
    public ResponseEntity<BedResponse> create(@RequestBody BedRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bedService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<BedResponse>> getAll() {
        return ResponseEntity.ok(bedService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BedResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bedService.getById(id));
    }

    @GetMapping("/available")
    public ResponseEntity<List<BedResponse>> getAvailable() {
        return ResponseEntity.ok(bedService.getAvailableBeds());
    }

    @GetMapping("/type/{bedType}")
    public ResponseEntity<List<BedResponse>> getByType(@PathVariable BedType bedType) {
        return ResponseEntity.ok(bedService.getByType(bedType));
    }

    @GetMapping("/available/type/{bedType}")
    public ResponseEntity<List<BedResponse>> getAvailableByType(@PathVariable BedType bedType) {
        return ResponseEntity.ok(bedService.getAvailableByType(bedType));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BedResponse> update(@PathVariable Long id,
                                              @RequestBody BedRequest request) {
        return ResponseEntity.ok(bedService.update(id, request));
    }

    @PatchMapping("/{id}/occupy")
    public ResponseEntity<BedResponse> markOccupied(@PathVariable Long id) {
        return ResponseEntity.ok(bedService.markOccupied(id));
    }

    @PatchMapping("/{id}/release")
    public ResponseEntity<BedResponse> markAvailable(@PathVariable Long id) {
        return ResponseEntity.ok(bedService.markAvailable(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        bedService.delete(id);
        return ResponseEntity.ok("Bed deleted successfully");
    }
}
