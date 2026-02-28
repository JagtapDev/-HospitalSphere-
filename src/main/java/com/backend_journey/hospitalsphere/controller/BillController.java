package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.BillStatus;
import com.backend_journey.hospitalsphere.requestDto.BillRequest;
import com.backend_journey.hospitalsphere.responseDto.BillResponse;
import com.backend_journey.hospitalsphere.service.BillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/bills")
@RequiredArgsConstructor
public class BillController {

    private final BillService billService;

    @PostMapping
    public ResponseEntity<BillResponse> create(@RequestBody BillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(billService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<BillResponse>> getAll() {
        return ResponseEntity.ok(billService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(billService.getById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<BillResponse>> getByPatient(@PathVariable Long patientId) {
        return ResponseEntity.ok(billService.getByPatient(patientId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BillResponse>> getByStatus(@PathVariable BillStatus status) {
        return ResponseEntity.ok(billService.getByStatus(status));
    }

    @GetMapping("/unpaid")
    public ResponseEntity<List<BillResponse>> getUnpaid() {
        return ResponseEntity.ok(billService.getUnpaidBills());
    }

    @GetMapping("/outstanding-amount")
    public ResponseEntity<BigDecimal> getOutstandingAmount() {
        return ResponseEntity.ok(billService.getTotalOutstanding());
    }
}