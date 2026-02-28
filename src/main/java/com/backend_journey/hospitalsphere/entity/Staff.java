package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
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
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "staff_id")
    private Long staffId;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StaffRole role;

    @Enumerated(EnumType.STRING)
    private Shift shift = Shift.MORNING;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;              // null for technicians

    @ManyToOne
    @JoinColumn(name = "centre_id")
    private DiagnosisCentre diagnosisCentre;    // null for non-technicians

    @Column(name = "joining_date")
    private LocalDate joiningDate;

    private BigDecimal salary;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}