package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Consultation;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.entity.Visit;
import com.backend_journey.hospitalsphere.enumPack.Decision;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConsultationRepository extends JpaRepository<Consultation, Long> {

    List<Consultation> findByPatient(Patient patient);
    List<Consultation> findByGeneralDoctor(Doctor doctor);
    List<Consultation> findByDecision(Decision decision);
    List<Consultation> findByReferredSpecialist(Doctor specialist);
    Optional<Consultation> findByVisit(Visit visit);

    // Get all SERIOUS cases referred to a specialist
    @Query("SELECT c FROM Consultation c " +
            "WHERE c.decision = 'SERIOUS' " +
            "AND c.referredSpecialist = :specialist")
    List<Consultation> findSeriousCasesBySpecialist(@Param("specialist") Doctor specialist);

    // Get consultation by patient with decision filter
    List<Consultation> findByPatientAndDecision(Patient patient, Decision decision);
}