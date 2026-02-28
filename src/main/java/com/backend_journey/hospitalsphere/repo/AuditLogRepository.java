package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.AuditLog;
import com.backend_journey.hospitalsphere.enumPack.AuditAction;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByUserId(Long userId);
    List<AuditLog> findByAction(AuditAction action);
    List<AuditLog> findByTableName(String tableName);
    List<AuditLog> findByUserRole(String userRole);
    List<AuditLog> findByTableNameAndRecordId(String tableName, Long recordId);

    // Get full audit trail for a specific record
    @Query("SELECT al FROM AuditLog al " +
            "WHERE al.tableName = :tableName " +
            "AND al.recordId = :recordId " +
            "ORDER BY al.createdAt DESC")
    List<AuditLog> findRecordHistory(
            @Param("tableName") String tableName,
            @Param("recordId") Long recordId
    );

    // Get all actions by a user today
    @Query("SELECT al FROM AuditLog al " +
            "WHERE al.userId = :userId " +
            "AND DATE(al.createdAt) = CURRENT_DATE " +
            "ORDER BY al.createdAt DESC")
    List<AuditLog> findTodaysActionsByUser(@Param("userId") Long userId);

    // Get recent audit logs
    @Query("SELECT al FROM AuditLog al ORDER BY al.createdAt DESC")

    List<AuditLog> findRecentLogs(Pageable pageable);
}
