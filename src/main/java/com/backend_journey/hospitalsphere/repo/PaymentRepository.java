package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Bill;
import com.backend_journey.hospitalsphere.entity.Payment;
import com.backend_journey.hospitalsphere.enumPack.PaymentMode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByBill(Bill bill);
    List<Payment> findByBillBillId(Long billId);
    List<Payment> findByPaymentMode(PaymentMode paymentMode);

    // Total paid amount for a bill
    @Query("SELECT COALESCE(SUM(p.amount), 0) FROM Payment p WHERE p.bill = :bill")
    BigDecimal getTotalPaidForBill(@Param("bill") Bill bill);

    // Get payments by transaction reference
    Optional<Payment> findByTransactionReference(String transactionReference);
}