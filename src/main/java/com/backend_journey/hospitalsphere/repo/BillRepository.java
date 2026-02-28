package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Bill;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.entity.Visit;
import com.backend_journey.hospitalsphere.enumPack.BillStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByPatient(Patient patient);
    List<Bill> findByStatus(BillStatus status);
    Optional<Bill> findByVisit(Visit visit);
    List<Bill> findByPatientAndStatus(Patient patient, BillStatus status);

    // Get bills with outstanding balance
    @Query("SELECT b FROM Bill b " +
            "WHERE b.status != 'PAID' " +
            "ORDER BY b.createdAt DESC")
    List<Bill> findUnpaidBills();

    // Total outstanding amount for dashboard
    @Query("SELECT COALESCE(SUM(b.totalAmount - b.insuranceAmount), 0) " +
            "FROM Bill b WHERE b.status != 'PAID'")
    BigDecimal getTotalOutstandingAmount();

    // Count for dashboard
    Long countByStatus(BillStatus status);
}
