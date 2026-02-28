package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

    List<Prescription> findByPatient(Patient patient);
    List<Prescription> findByDoctor(Doctor doctor);
    List<Prescription> findByConsultation(Consultation consultation);
    List<Prescription> findByVisit(Visit visit);

    // Get all medicines for a patient
    @Query("SELECT pr FROM Prescription pr " +
            "WHERE pr.patient = :patient " +
            "ORDER BY pr.createdAt DESC")
    List<Prescription> findPatientMedicineHistory(@Param("patient") Patient patient);
}