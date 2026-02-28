package com.backend_journey.hospitalsphere.requestDto;

import com.backend_journey.hospitalsphere.enumPack.BloodGroup;
import com.backend_journey.hospitalsphere.enumPack.Gender;
import com.backend_journey.hospitalsphere.enumPack.PatientStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientRequest {
    private String fullName;
    private String email;
    private String phone;
    private LocalDate dateOfBirth;
    private Gender gender;
    private BloodGroup bloodGroup;
    private String address;
    private String reason;
    private PatientStatus status;
    private Long assignedDoctorId;
}
