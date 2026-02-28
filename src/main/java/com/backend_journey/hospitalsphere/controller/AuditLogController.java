package com.backend_journey.hospitalsphere.controller;

import com.backend_journey.hospitalsphere.enumPack.AuditAction;
import com.backend_journey.hospitalsphere.requestDto.AuditLogRequest;
import com.backend_journey.hospitalsphere.responseDto.AuditLogResponse;
import com.backend_journey.hospitalsphere.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/audit-logs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    @PostMapping
    public ResponseEntity<AuditLogResponse> create(@RequestBody AuditLogRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(auditLogService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<AuditLogResponse>> getAll() {
        return ResponseEntity.ok(auditLogService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditLogResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(auditLogService.getById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AuditLogResponse>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogService.getByUserId(userId));
    }

    @GetMapping("/action/{action}")
    public ResponseEntity<List<AuditLogResponse>> getByAction(@PathVariable AuditAction action) {
        return ResponseEntity.ok(auditLogService.getByAction(action));
    }

    @GetMapping("/table/{tableName}")
    public ResponseEntity<List<AuditLogResponse>> getByTable(@PathVariable String tableName) {
        return ResponseEntity.ok(auditLogService.getByTable(tableName));
    }

    @GetMapping("/history/{tableName}/{recordId}")
    public ResponseEntity<List<AuditLogResponse>> getRecordHistory(
            @PathVariable String tableName,
            @PathVariable Long recordId) {
        return ResponseEntity.ok(auditLogService.getRecordHistory(tableName, recordId));
    }

    @GetMapping("/user/{userId}/today")
    public ResponseEntity<List<AuditLogResponse>> getTodaysByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(auditLogService.getTodaysActionsByUser(userId));
    }
}