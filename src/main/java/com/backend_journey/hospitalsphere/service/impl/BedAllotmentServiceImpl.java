package com.backend_journey.hospitalsphere.service.impl;


import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Bed;
import com.backend_journey.hospitalsphere.entity.BedAllotment;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.repo.BedAllotmentRepository;
import com.backend_journey.hospitalsphere.repo.BedRepository;
import com.backend_journey.hospitalsphere.repo.PatientRepository;
import com.backend_journey.hospitalsphere.requestDto.BedAllotmentRequest;
import com.backend_journey.hospitalsphere.responseDto.BedAllotmentResponse;
import com.backend_journey.hospitalsphere.service.BedAllotmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

// BedAllotmentServiceImpl.java
@Service
@RequiredArgsConstructor
public class BedAllotmentServiceImpl implements BedAllotmentService {

    private final BedAllotmentRepository bedAllotmentRepository;
    private final PatientRepository patientRepository;
    private final BedRepository bedRepository;

    @Override
    public BedAllotmentResponse allotBed(BedAllotmentRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        Bed bed = bedRepository.findById(request.getBedId())
                .orElseThrow(() -> new  ResourceNotFoundException("Bed not found with id: " + request.getBedId()));

        // check bed is not already occupied
        if (Boolean.TRUE.equals(bed.getIsOccupied())) {
            throw new  ResourceNotFoundException("Bed is already occupied: " + bed.getBedNumber());
        }

        // check patient does not already have an active allotment
        if (bedAllotmentRepository.findByPatientAndIsActive(patient, true).isPresent()) {
            throw new  ResourceNotFoundException("Patient already has an active bed allotment");
        }

        BedAllotment allotment = new BedAllotment();
        allotment.setPatient(patient);
        allotment.setBed(bed);
        allotment.setAllottedOn(LocalDateTime.now());
        allotment.setIsActive(true);

        // mark bed as occupied
        bed.setIsOccupied(true);
        bedRepository.save(bed);

        return mapToResponse(bedAllotmentRepository.save(allotment));
    }

    @Override
    public BedAllotmentResponse getById(Long id) {
        return mapToResponse(bedAllotmentRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bed allotment not found with id: " + id)));
    }

    @Override
    public List<BedAllotmentResponse> getAll() {
        return bedAllotmentRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BedAllotmentResponse> getActiveAllotments() {
        return bedAllotmentRepository.findAllActiveAllotments().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public BedAllotmentResponse getActiveByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new  ResourceNotFoundException("Patient not found with id: " + patientId));
        BedAllotment allotment = bedAllotmentRepository.findByPatientAndIsActive(patient, true)
                .orElseThrow(() -> new ResourceNotFoundException("No active bed allotment found for patient id: " + patientId));
        return mapToResponse(allotment);
    }

    @Override
    public BedAllotmentResponse releaseBed(Long id) {
        BedAllotment allotment = bedAllotmentRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bed allotment not found with id: " + id));

        if (Boolean.FALSE.equals(allotment.getIsActive())) {
            throw new  ResourceNotFoundException("Bed allotment is already released");
        }

        // release the allotment
        allotment.setIsActive(false);
        allotment.setReleasedOn(LocalDateTime.now());

        // mark bed as available again
        Bed bed = allotment.getBed();
        bed.setIsOccupied(false);
        bedRepository.save(bed);

        return mapToResponse(bedAllotmentRepository.save(allotment));
    }

    private BedAllotmentResponse mapToResponse(BedAllotment ba) {
        BedAllotmentResponse response = new BedAllotmentResponse();
        response.setAllotmentId(ba.getAllotmentId());
        response.setPatientId(ba.getPatient().getPatientId());
        response.setPatientName(ba.getPatient().getFullName());
        response.setBedId(ba.getBed().getBedId());
        response.setBedNumber(ba.getBed().getBedNumber());
        response.setBedType(ba.getBed().getBedType().name());
        response.setWard(ba.getBed().getWard());
        response.setAllottedOn(ba.getAllottedOn());
        response.setReleasedOn(ba.getReleasedOn());
        response.setIsActive(ba.getIsActive());
        return response;
    }
}