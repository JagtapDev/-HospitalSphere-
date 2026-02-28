package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.DiagnosisCentre;
import com.backend_journey.hospitalsphere.enumPack.CentreType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DiagnosisCentreRepository extends JpaRepository<DiagnosisCentre, Long> {

    Optional<DiagnosisCentre> findByCentreType(CentreType centreType);
    boolean existsByCentreType(CentreType centreType);
}
