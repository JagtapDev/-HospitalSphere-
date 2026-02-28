package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.entity.DiagnosisCentre;
import com.backend_journey.hospitalsphere.entity.Staff;
import com.backend_journey.hospitalsphere.enumPack.Shift;
import com.backend_journey.hospitalsphere.enumPack.StaffRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByRole(StaffRole role);
    List<Staff> findByShift(Shift shift);
    List<Staff> findByDepartment(Department department);
    List<Staff> findByDiagnosisCentre(DiagnosisCentre diagnosisCentre);
    List<Staff> findByRoleAndShift(StaffRole role, Shift shift);
    Optional<Staff> findByEmail(String email);
    boolean existsByEmail(String email);

    // Get all technicians with their centre
    @Query("SELECT s FROM Staff s " +
            "LEFT JOIN FETCH s.diagnosisCentre " +
            "WHERE s.role = 'TECHNICIAN'")
    List<Staff> findAllTechnicians();
}
