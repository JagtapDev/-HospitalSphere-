package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Bed;
import com.backend_journey.hospitalsphere.enumPack.BedType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BedRepository extends JpaRepository<Bed, Long> {

    List<Bed> findByIsOccupied(Boolean isOccupied);
    List<Bed> findByBedType(BedType bedType);
    List<Bed> findByBedTypeAndIsOccupied(BedType bedType, Boolean isOccupied);
    Optional<Bed> findByBedNumber(String bedNumber);
    boolean existsByBedNumber(String bedNumber);

    // Count queries for dashboard
    Long countByIsOccupied(Boolean isOccupied);

    Long countByBedTypeAndIsOccupied(BedType bedType, boolean b);
}
