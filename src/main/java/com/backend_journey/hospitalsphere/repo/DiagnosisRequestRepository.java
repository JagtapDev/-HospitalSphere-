package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.*;
import com.backend_journey.hospitalsphere.enumPack.DiagnosisStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiagnosisRequestRepository extends JpaRepository<DiagnosisRequest, Long> {

    List<DiagnosisRequest> findByPatient(Patient patient);
    List<DiagnosisRequest> findByStatus(DiagnosisStatus status);
    List<DiagnosisRequest> findByDoctor(Doctor doctor);
    List<DiagnosisRequest> findByTechnician(Staff technician);
    List<DiagnosisRequest> findByDiagnosisCentre(DiagnosisCentre centre);
    List<DiagnosisRequest> findByVisit(Visit visit);
    List<DiagnosisRequest> findByConsultation(Consultation consultation);
    List<DiagnosisRequest> findByPatientAndStatus(Patient patient, DiagnosisStatus status);

    // Get pending tests for a specific centre
    @Query("SELECT dr FROM DiagnosisRequest dr " +
            "WHERE dr.diagnosisCentre = :centre " +
            "AND dr.status = 'PENDING' " +
            "ORDER BY dr.testDate ASC")
    List<DiagnosisRequest> findPendingTestsByCentre(
            @Param("centre") DiagnosisCentre centre
    );

    // Count for dashboard
    Long countByStatus(DiagnosisStatus status);
}