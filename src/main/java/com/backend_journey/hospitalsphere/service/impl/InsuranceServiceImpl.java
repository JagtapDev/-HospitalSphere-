package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Insurance;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.repo.InsuranceRepository;
import com.backend_journey.hospitalsphere.repo.PatientRepository;
import com.backend_journey.hospitalsphere.requestDto.InsuranceRequest;
import com.backend_journey.hospitalsphere.responseDto.InsuranceResponse;
import com.backend_journey.hospitalsphere.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Override
    public InsuranceResponse create(InsuranceRequest request) {

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + request.getPatientId()));

        // one patient can have only one insurance record
        if (insuranceRepository.findByPatient(patient).isPresent()) {
            throw new ResourceNotFoundException("Insurance record already exists for patient id: " + request.getPatientId());
        }

        // if hasInsurance is true, policy id must be present
        if (Boolean.TRUE.equals(request.getHasInsurance()) && request.getInsurancePolicyId() == null) {
            throw new ResourceNotFoundException("Policy ID is required when hasInsurance is true");
        }

        // policy id must be unique
        if (request.getInsurancePolicyId() != null &&
                insuranceRepository.existsByInsurancePolicyId(request.getInsurancePolicyId())) {
            throw new ResourceNotFoundException("Insurance policy ID already exists: " + request.getInsurancePolicyId());
        }

        Insurance insurance = new Insurance();
        insurance.setPatient(patient);
        insurance.setHasInsurance(request.getHasInsurance());
        insurance.setInsuranceName(request.getInsuranceName());
        insurance.setInsurancePolicyId(request.getInsurancePolicyId());
        insurance.setInsuranceHolder(request.getInsuranceHolder());
        insurance.setCompanyName(request.getCompanyName());
        insurance.setAmountCovered(request.getAmountCovered() != null
                ? request.getAmountCovered() : BigDecimal.ZERO);
        insurance.setValidFrom(request.getValidFrom());
        insurance.setValidUntil(request.getValidUntil());

        return mapToResponse(insuranceRepository.save(insurance));
    }

    @Override
    public InsuranceResponse getById(Long id) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance not found with id: " + id));
        return mapToResponse(insurance);
    }

    @Override
    public InsuranceResponse getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id: " + patientId));
        Insurance insurance = insuranceRepository.findByPatient(patient)
                .orElseThrow(() -> new ResourceNotFoundException("No insurance record found for patient id: " + patientId));
        return mapToResponse(insurance);
    }

    @Override
    public List<InsuranceResponse> getAll() {
        return insuranceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<InsuranceResponse> getByHasInsurance(Boolean hasInsurance) {
        return insuranceRepository.findByHasInsurance(hasInsurance)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<InsuranceResponse> getExpiringInsurance() {
        // insurance expiring in next 6 months
        LocalDate sixMonthsLater = LocalDate.now().plusMonths(6);
        return insuranceRepository.findExpiringInsurance(sixMonthsLater)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public InsuranceResponse update(Long id, InsuranceRequest request) {
        Insurance insurance = insuranceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance not found with id: " + id));

        // if switching to hasInsurance = true, policy id is required
        if (Boolean.TRUE.equals(request.getHasInsurance()) && request.getInsurancePolicyId() == null) {
            throw new ResourceNotFoundException("Policy ID is required when hasInsurance is true");
        }

        insurance.setHasInsurance(request.getHasInsurance());
        insurance.setInsuranceName(request.getInsuranceName());
        insurance.setInsurancePolicyId(request.getInsurancePolicyId());
        insurance.setInsuranceHolder(request.getInsuranceHolder());
        insurance.setCompanyName(request.getCompanyName());
        insurance.setAmountCovered(request.getAmountCovered() != null
                ? request.getAmountCovered() : BigDecimal.ZERO);
        insurance.setValidFrom(request.getValidFrom());
        insurance.setValidUntil(request.getValidUntil());

        return mapToResponse(insuranceRepository.save(insurance));
    }

    @Override
    public void delete(Long id) {
        if (!insuranceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Insurance not found with id: " + id);
        }
        insuranceRepository.deleteById(id);
    }

    // private mapper
    private InsuranceResponse mapToResponse(Insurance i) {
        InsuranceResponse response = new InsuranceResponse();
        response.setInsuranceId(i.getInsuranceId());
        response.setPatientId(i.getPatient().getPatientId());
        response.setPatientName(i.getPatient().getFullName());
        response.setHasInsurance(i.getHasInsurance());
        response.setInsuranceName(i.getInsuranceName());
        response.setInsurancePolicyId(i.getInsurancePolicyId());
        response.setInsuranceHolder(i.getInsuranceHolder());
        response.setCompanyName(i.getCompanyName());
        response.setAmountCovered(i.getAmountCovered());
        response.setValidFrom(i.getValidFrom());
        response.setValidUntil(i.getValidUntil());
        return response;
    }
}
