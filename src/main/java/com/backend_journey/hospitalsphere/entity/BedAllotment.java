package com.backend_journey.hospitalsphere.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "bed_allotment")
public class BedAllotment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allotment_id")
    private Long allotmentId;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "bed_id", nullable = false)
    private Bed bed;

    @Column(name = "allotted_on")
    private LocalDateTime allottedOn;

    @Column(name = "released_on")
    private LocalDateTime releasedOn;

    @Column(name = "is_active")
    private Boolean isActive = true;

}