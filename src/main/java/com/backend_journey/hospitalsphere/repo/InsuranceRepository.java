package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Insurance;
import com.backend_journey.hospitalsphere.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface InsuranceRepository extends JpaRepository<Insurance, Long> {

    Optional<Insurance> findByPatient(Patient patient);
    Optional<Insurance> findByPatientPatientId(Long patientId);
    List<Insurance> findByHasInsurance(Boolean hasInsurance);
    Optional<Insurance> findByInsurancePolicyId(String policyId);
    boolean existsByInsurancePolicyId(String policyId);

    // Insurance expiring within 6 months
    @Query("SELECT i FROM Insurance i WHERE i.hasInsurance = true " +
            "AND i.validUntil BETWEEN CURRENT_DATE AND :sixMonthsLater")
    List<Insurance> findExpiringInsurance(@Param("sixMonthsLater") LocalDate sixMonthsLater);
}
