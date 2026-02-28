package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.DiagnosisStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "diagnosis_request")
public class DiagnosisRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Long requestId;

    @ManyToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "centre_id", nullable = false)
    private DiagnosisCentre diagnosisCentre;

    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "technician_id")
    private Staff technician;                   // nullable

    @Column(name = "test_date", nullable = false)
    private LocalDateTime testDate;

    private String result;

    @Column(name = "report_file_url")
    private String reportFileUrl;

    @Enumerated(EnumType.STRING)
    private DiagnosisStatus status = DiagnosisStatus.PENDING;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}