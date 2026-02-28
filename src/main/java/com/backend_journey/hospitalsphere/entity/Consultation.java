package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.Decision;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "consultation")
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "consultation_id")
    private Long consultationId;

    @OneToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "general_doctor_id", nullable = false)
    private Doctor generalDoctor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Decision decision;

    @Column(name = "diagnosis_notes")
    private String diagnosisNotes;

    @ManyToOne
    @JoinColumn(name = "referred_specialist_id")
    private Doctor referredSpecialist;          // null if MINOR

    @ManyToOne
    @JoinColumn(name = "referred_dept_id")
    private Department referredDepartment;      // null if MINOR

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}