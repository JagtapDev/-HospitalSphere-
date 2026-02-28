package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.SurgeryOutcome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SurgeryRepository extends JpaRepository<Surgery, Long> {

    List<Surgery> findByPatient(Patient patient);
    List<Surgery> findByOutcome(SurgeryOutcome outcome);
    List<Surgery> findByPerformedBy(Doctor doctor);
    List<Surgery> findByDepartment(Department department);
    List<Surgery> findByVisit(Visit visit);

    // Get surgeries by date range
    @Query("SELECT s FROM Surgery s " +
            "WHERE s.surgeryDate BETWEEN :startDate AND :endDate " +
            "ORDER BY s.surgeryDate ASC")
    List<Surgery> findByDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    // Get in progress surgeries
    @Query("SELECT s FROM Surgery s WHERE s.outcome = 'IN_PROGRESS'")
    List<Surgery> findOngoingSurgeries();

    // Count for dashboard
    Long countByOutcome(SurgeryOutcome outcome);
}
