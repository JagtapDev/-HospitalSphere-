package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.AuditAction;
import com.backend_journey.hospitalsphere.requestDto.AuditLogRequest;
import com.backend_journey.hospitalsphere.responseDto.AuditLogResponse;

import java.util.List;

public interface AuditLogService {
    AuditLogResponse create(AuditLogRequest request);
    AuditLogResponse getById(Long id);
    List<AuditLogResponse> getAll();
    List<AuditLogResponse> getByUserId(Long userId);
    List<AuditLogResponse> getByAction(AuditAction action);
    List<AuditLogResponse> getByTable(String tableName);
    List<AuditLogResponse> getRecordHistory(String tableName, Long recordId);
    List<AuditLogResponse> getTodaysActionsByUser(Long userId);
}
