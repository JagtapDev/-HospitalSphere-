package com.backend_journey.hospitalsphere.entity;

import com.backend_journey.hospitalsphere.enumPack.BedType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "bed")
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bed_id")
    private Long bedId;

    @Column(name = "bed_number", nullable = false, unique = true)
    private String bedNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "bed_type", nullable = false)
    private BedType bedType;

    private String ward;

    @Column(name = "is_occupied")
    private Boolean isOccupied = false;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

}