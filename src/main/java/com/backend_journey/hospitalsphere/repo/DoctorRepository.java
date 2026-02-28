package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByDoctorType(DoctorType doctorType);
    List<Doctor> findByAvailable(Boolean available);
    List<Doctor> findByDepartment(Department department);
    List<Doctor> findByDoctorTypeAndAvailable(DoctorType doctorType, Boolean available);
    Optional<Doctor> findByEmail(String email);
    boolean existsByEmail(String email);

    // Count queries for dashboard
    Long countByAvailable(Boolean available);
    Long countByDoctorType(DoctorType doctorType);
}
