package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Appointment;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.entity.Visit;
import com.backend_journey.hospitalsphere.enumPack.VisitStatus;
import com.backend_journey.hospitalsphere.enumPack.VisitType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VisitRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByPatient(Patient patient);
    List<Visit> findByDoctor(Doctor doctor);
    List<Visit> findByStatus(VisitStatus status);
    List<Visit> findByVisitType(VisitType visitType);
    List<Visit> findByPatientAndStatus(Patient patient, VisitStatus status);
    Optional<Visit> findByAppointment(Appointment appointment);

    // Get all open visits ordered by date
    @Query("SELECT v FROM Visit v " +
            "WHERE v.status = 'OPEN' " +
            "ORDER BY v.visitDate ASC")
    List<Visit> findAllOpenVisits();

    // Get patient visit history
    @Query("SELECT v FROM Visit v " +
            "WHERE v.patient = :patient " +
            "ORDER BY v.visitDate DESC")
    List<Visit> findPatientHistory(@Param("patient") Patient patient);

    // Count for dashboard
    Long countByStatus(VisitStatus status);
    Long countByVisitType(VisitType visitType);
}
