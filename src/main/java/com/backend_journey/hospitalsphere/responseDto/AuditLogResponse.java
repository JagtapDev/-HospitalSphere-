package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AuditLogResponse {
    private Long auditId;
    private Long userId;
    private String userRole;
    private String action;
    private String tableName;
    private Long recordId;
    private String oldValue;
    private String newValue;
    private String description;
    private String ipAddress;
    private LocalDateTime createdAt;
}
