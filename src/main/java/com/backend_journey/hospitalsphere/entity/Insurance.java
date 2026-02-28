package com.backend_journey.hospitalsphere.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "insurance")
public class Insurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "insurance_id")
    private Long insuranceId;

    @OneToOne
    @JoinColumn(name = "patient_id", nullable = false, unique = true)
    private Patient patient;

    @Column(name = "has_insurance")
    private Boolean hasInsurance = false;

    @Column(name = "insurance_name")
    private String insuranceName;

    @Column(name = "insurance_policy_id", unique = true)
    private String insurancePolicyId;

    @Column(name = "insurance_holder")
    private String insuranceHolder;

    @Column(name = "company_name")
    private String companyName;

    @Column(name = "amount_covered")
    private BigDecimal amountCovered = BigDecimal.ZERO;

    @Column(name = "valid_from")
    private LocalDate validFrom;

    @Column(name = "valid_until")
    private LocalDate validUntil;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}