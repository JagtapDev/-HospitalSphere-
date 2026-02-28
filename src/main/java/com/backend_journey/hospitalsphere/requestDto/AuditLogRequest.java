package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.AuditAction;
import lombok.Data;

@Data
public class AuditLogRequest {
    private Long userId;
    private String userRole;
    private AuditAction action;
    private String tableName;
    private Long recordId;
    private String oldValue;
    private String newValue;
    private String description;
    private String ipAddress;
}
