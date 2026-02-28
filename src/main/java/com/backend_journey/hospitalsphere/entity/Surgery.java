package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.SurgeryOutcome;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "surgery")
public class Surgery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "surgery_id")
    private Long surgeryId;

    @ManyToOne
    @JoinColumn(name = "visit_id", nullable = false)
    private Visit visit;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    @ManyToOne
    @JoinColumn(name = "diagnosis_request_id")
    private DiagnosisRequest diagnosisRequest;  // nullable

    @ManyToOne
    @JoinColumn(name = "performed_by", nullable = false)
    private Doctor performedBy;

    @ManyToOne
    @JoinColumn(name = "assisted_by")
    private Doctor assistedBy;                  // nullable

    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @ManyToOne
    @JoinColumn(name = "bed_allotment_id")
    private BedAllotment bedAllotment;          // nullable

    @Column(name = "surgery_type", nullable = false)
    private String surgeryType;

    @Column(name = "surgery_date", nullable = false)
    private LocalDateTime surgeryDate;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "operation_theatre")
    private String operationTheatre;

    @Enumerated(EnumType.STRING)
    private SurgeryOutcome outcome = SurgeryOutcome.IN_PROGRESS;

    @Column(name = "post_op_notes")
    private String postOpNotes;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}