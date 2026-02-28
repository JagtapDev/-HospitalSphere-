package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "doctor_type", nullable = false)
    private DoctorType doctorType;

    private String specialization;
    private String qualification;

    @Column(name = "experience_years")
    private Integer experienceYears = 0;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private Boolean available = true;

    @Column(name = "joining_date")
    private LocalDate joiningDate;

    private BigDecimal salary;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

}