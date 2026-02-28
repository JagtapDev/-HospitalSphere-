package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Bed;
import com.backend_journey.hospitalsphere.entity.BedAllotment;
import com.backend_journey.hospitalsphere.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BedAllotmentRepository extends JpaRepository<BedAllotment, Long> {

    List<BedAllotment> findByIsActive(Boolean isActive);
    List<BedAllotment> findByPatient(Patient patient);
    Optional<BedAllotment> findByPatientAndIsActive(Patient patient, Boolean isActive);
    Optional<BedAllotment> findByBedAndIsActive(Bed bed, Boolean isActive);

    // Check if bed is currently active
    boolean existsByBedAndIsActive(Bed bed, Boolean isActive);

    // Get all active allotments with patient info
    @Query("SELECT ba FROM BedAllotment ba " +
            "JOIN FETCH ba.patient p " +
            "JOIN FETCH ba.bed b " +
            "WHERE ba.isActive = true")
    List<BedAllotment> findAllActiveAllotments();
}
