package com.backend_journey.hospitalsphere.repo;

import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.enumPack.BloodGroup;
import com.backend_journey.hospitalsphere.enumPack.Gender;
import com.backend_journey.hospitalsphere.enumPack.PatientStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByStatus(PatientStatus status);
    List<Patient> findByBloodGroup(BloodGroup bloodGroup);
    List<Patient> findByGender(Gender gender);
    List<Patient> findByAssignedDoctor(Doctor doctor);
    List<Patient> findByAssignedDoctorAndStatus(Doctor doctor, PatientStatus status);
    Optional<Patient> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);

    // Count queries for dashboard
    Long countByStatus(PatientStatus status);
}
