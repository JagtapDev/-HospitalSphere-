package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.CentreType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "diagnosis_centre")
public class DiagnosisCentre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "centre_id")
    private Long centreId;

    @Enumerated(EnumType.STRING)
    @Column(name = "centre_type", nullable = false, unique = true)
    private CentreType centreType;

    private String location;
    private String contact;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}