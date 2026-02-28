package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Department;
import com.backend_journey.hospitalsphere.entity.Doctor;
import com.backend_journey.hospitalsphere.enumPack.DoctorType;
import com.backend_journey.hospitalsphere.repo.DepartmentRepository;
import com.backend_journey.hospitalsphere.repo.DoctorRepository;
import com.backend_journey.hospitalsphere.requestDto.DoctorRequest;
import com.backend_journey.hospitalsphere.responseDto.DoctorResponse;
import com.backend_journey.hospitalsphere.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
    @RequiredArgsConstructor
    public class DoctorServiceImpl implements DoctorService {

        private final DoctorRepository doctorRepository;
        private final DepartmentRepository departmentRepository;

        @Override
        public DoctorResponse create(DoctorRequest request) {
            if (doctorRepository.existsByEmail(request.getEmail())) {
                throw new ResourceNotFoundException("Doctor already exists with email: " + request.getEmail());

            }
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

            Doctor doctor = new Doctor();
            doctor.setFullName(request.getFullName());
            doctor.setEmail(request.getEmail());
            doctor.setPhone(request.getPhone());
            doctor.setDoctorType(request.getDoctorType());
            doctor.setSpecialization(request.getSpecialization());
            doctor.setQualification(request.getQualification());
            doctor.setExperienceYears(request.getExperienceYears());
            doctor.setDepartment(department);
            doctor.setAvailable(true);
            doctor.setJoiningDate(request.getJoiningDate());
            doctor.setSalary(request.getSalary());

            return mapToResponse(doctorRepository.save(doctor));
        }

        @Override
        public DoctorResponse getById(Long id) {
            return mapToResponse(doctorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id)));
        }

        @Override
        public List<DoctorResponse> getAll() {
            return doctorRepository.findAll().stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
        }

        @Override
        public List<DoctorResponse> getByType(DoctorType doctorType) {
            return doctorRepository.findByDoctorType(doctorType).stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
        }

        @Override
        public List<DoctorResponse> getAvailableDoctors() {
            return doctorRepository.findByAvailable(true).stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
        }

        @Override
        public List<DoctorResponse> getByDepartment(Long departmentId) {
            Department department = departmentRepository.findById(departmentId)
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
            return doctorRepository.findByDepartment(department).stream()
                    .map(this::mapToResponse).collect(Collectors.toList());
        }

        @Override
        public DoctorResponse update(Long id, DoctorRequest request) {
            Doctor doctor = doctorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
            doctor.setFullName(request.getFullName());
            doctor.setPhone(request.getPhone());
            doctor.setSpecialization(request.getSpecialization());
            doctor.setQualification(request.getQualification());
            doctor.setExperienceYears(request.getExperienceYears());
            doctor.setSalary(request.getSalary());
            return mapToResponse(doctorRepository.save(doctor));
        }

        @Override
        public DoctorResponse updateAvailability(Long id, Boolean available) {
            Doctor doctor = doctorRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
            doctor.setAvailable(available);
            return mapToResponse(doctorRepository.save(doctor));
        }

        @Override
        public void delete(Long id) {
            if (!doctorRepository.existsById(id)) {
                throw new ResourceNotFoundException("Doctor not found with id: " + id);
            }
            doctorRepository.deleteById(id);
        }

        private DoctorResponse mapToResponse(Doctor d) {
            DoctorResponse response = new DoctorResponse();
            response.setDoctorId(d.getDoctorId());
            response.setFullName(d.getFullName());
            response.setEmail(d.getEmail());
            response.setPhone(d.getPhone());
            response.setDoctorType(d.getDoctorType().name());
            response.setSpecialization(d.getSpecialization());
            response.setQualification(d.getQualification());
            response.setExperienceYears(d.getExperienceYears());
            response.setDepartmentName(d.getDepartment() != null ? d.getDepartment().getName().name() : null);
            response.setAvailable(d.getAvailable());
            response.setJoiningDate(d.getJoiningDate());
            response.setCreatedAt(d.getCreatedAt());
            return response;
        }
}
