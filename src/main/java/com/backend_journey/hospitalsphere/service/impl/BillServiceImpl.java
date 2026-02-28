package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Bill;
import com.backend_journey.hospitalsphere.entity.Insurance;
import com.backend_journey.hospitalsphere.entity.Patient;
import com.backend_journey.hospitalsphere.entity.Visit;
import com.backend_journey.hospitalsphere.enumPack.BillStatus;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.requestDto.BillRequest;
import com.backend_journey.hospitalsphere.requestDto.PaymentRequest;
import com.backend_journey.hospitalsphere.responseDto.BillResponse;
import com.backend_journey.hospitalsphere.responseDto.PaymentResponse;
import com.backend_journey.hospitalsphere.service.BillService;
import com.backend_journey.hospitalsphere.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BillServiceImpl implements BillService {

    private final BillRepository billRepository;
    private final PatientRepository patientRepository;
    private final VisitRepository visitRepository;
    private final InsuranceRepository insuranceRepository;
    private final PaymentRepository paymentRepository;

    @Override
    public BillResponse create(BillRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Visit visit = visitRepository.findById(request.getVisitId())
                .orElseThrow(() -> new  ResourceNotFoundException("Visit not found"));

        Bill bill = new Bill();
        bill.setPatient(patient);
        bill.setVisit(visit);
        bill.setTotalAmount(request.getTotalAmount());
        bill.setInsuranceAmount(request.getInsuranceAmount());
        bill.setStatus(BillStatus.PENDING);

        if (request.getInsuranceId() != null) {
            Insurance insurance = insuranceRepository.findById(request.getInsuranceId())
                    .orElseThrow(() -> new  ResourceNotFoundException("Insurance not found"));
            bill.setInsurance(insurance);
        }

        return mapToResponse(billRepository.save(bill));
    }

    @Override
    public BillResponse getById(Long id) {
        return mapToResponse(billRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bill not found with id: " + id)));
    }

    @Override
    public List<BillResponse> getAll() {
        return billRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BillResponse> getByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new  ResourceNotFoundException("Patient not found"));
        return billRepository.findByPatient(patient).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BillResponse> getByStatus(BillStatus status) {
        return billRepository.findByStatus(status).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BillResponse> getUnpaidBills() {
        return billRepository.findUnpaidBills().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public BigDecimal getTotalOutstanding() {
        return billRepository.getTotalOutstandingAmount();
    }

    private BillResponse mapToResponse(Bill b) {
        BigDecimal totalPaid = paymentRepository.getTotalPaidForBill(b);
        BigDecimal balanceDue = b.getTotalAmount()
                .subtract(b.getInsuranceAmount())
                .subtract(totalPaid);

        BillResponse response = new BillResponse();
        response.setBillId(b.getBillId());
        response.setPatientId(b.getPatient().getPatientId());
        response.setPatientName(b.getPatient().getFullName());
        response.setPatientStatus(b.getPatient().getStatus().name());
        response.setVisitType(b.getVisit().getVisitType().name());
        response.setVisitDate(b.getVisit().getVisitDate());
        response.setTotalAmount(b.getTotalAmount());
        response.setInsuranceAmount(b.getInsuranceAmount());
        response.setTotalPaid(totalPaid);
        response.setBalanceDue(balanceDue);
        response.setStatus(b.getStatus().name());
        response.setBillDate(b.getCreatedAt());

        if (b.getInsurance() != null) {
            response.setHasInsurance(true);
            response.setInsuranceName(b.getInsurance().getInsuranceName());
            response.setCompanyName(b.getInsurance().getCompanyName());
            response.setInsurancePolicyId(b.getInsurance().getInsurancePolicyId());
        } else {
            response.setHasInsurance(false);
        }
        return response;
    }
}

