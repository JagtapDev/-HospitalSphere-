package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.enumPack.DepartmentName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    Optional<Department> findByName(DepartmentName name);
    List<Department> findByIsActive(Boolean isActive);
    boolean existsByName(DepartmentName name);
}
