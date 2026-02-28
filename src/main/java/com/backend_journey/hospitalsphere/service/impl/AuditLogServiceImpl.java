package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.AuditLog;
import com.backend_journey.hospitalsphere.enumPack.AuditAction;
import com.backend_journey.hospitalsphere.repo.AuditLogRepository;
import com.backend_journey.hospitalsphere.requestDto.AuditLogRequest;
import com.backend_journey.hospitalsphere.responseDto.AuditLogResponse;
import com.backend_journey.hospitalsphere.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Override
    public AuditLogResponse create(AuditLogRequest request) {
        AuditLog log = new AuditLog();
        log.setUserId(request.getUserId());
        log.setUserRole(request.getUserRole());
        log.setAction(request.getAction());
        log.setTableName(request.getTableName());
        log.setRecordId(request.getRecordId());
        log.setOldValue(request.getOldValue());
        log.setNewValue(request.getNewValue());
        log.setDescription(request.getDescription());
        log.setIpAddress(request.getIpAddress());
        return mapToResponse(auditLogRepository.save(log));
    }

    @Override
    public AuditLogResponse getById(Long id) {
        return mapToResponse(auditLogRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Audit log not found with id: " + id)));
    }

    @Override
    public List<AuditLogResponse> getAll() {
        return auditLogRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponse> getByUserId(Long userId) {
        return auditLogRepository.findByUserId(userId).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponse> getByAction(AuditAction action) {
        return auditLogRepository.findByAction(action).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponse> getByTable(String tableName) {
        return auditLogRepository.findByTableName(tableName).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponse> getRecordHistory(String tableName, Long recordId) {
        return auditLogRepository.findRecordHistory(tableName, recordId).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<AuditLogResponse> getTodaysActionsByUser(Long userId) {
        return auditLogRepository.findTodaysActionsByUser(userId).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    private AuditLogResponse mapToResponse(AuditLog a) {
        AuditLogResponse response = new AuditLogResponse();
        response.setAuditId(a.getAuditId());
        response.setUserId(a.getUserId());
        response.setUserRole(a.getUserRole());
        response.setAction(a.getAction().name());
        response.setTableName(a.getTableName());
        response.setRecordId(a.getRecordId());
        response.setOldValue(a.getOldValue());
        response.setNewValue(a.getNewValue());
        response.setDescription(a.getDescription());
        response.setIpAddress(a.getIpAddress());
        response.setCreatedAt(a.getCreatedAt());
        return response;
    }
}

