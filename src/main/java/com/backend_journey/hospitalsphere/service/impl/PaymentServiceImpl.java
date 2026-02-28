package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Bill;
import com.backend_journey.hospitalsphere.entity.Payment;
import com.backend_journey.hospitalsphere.enumPack.BillStatus;
import com.backend_journey.hospitalsphere.repo.BillRepository;
import com.backend_journey.hospitalsphere.repo.PaymentRepository;
import com.backend_journey.hospitalsphere.requestDto.PaymentRequest;
import com.backend_journey.hospitalsphere.responseDto.PaymentResponse;
import com.backend_journey.hospitalsphere.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final BillRepository billRepository;

    @Override
    public PaymentResponse makePayment(PaymentRequest request) {
        Bill bill = billRepository.findById(request.getBillId())
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));


        Payment payment = new Payment();
        payment.setBill(bill);
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode());
        payment.setTransactionReference(request.getTransactionReference());

        Payment saved = paymentRepository.save(payment);

        // update bill status after payment
        BigDecimal totalPaid = paymentRepository.getTotalPaidForBill(bill);
        BigDecimal due = bill.getTotalAmount().subtract(bill.getInsuranceAmount());

        if (totalPaid.compareTo(due) >= 0) {
            bill.setStatus(BillStatus.PAID);
        } else {
            bill.setStatus(BillStatus.PARTIAL);
        }
        billRepository.save(bill);

        return mapToResponse(saved);
    }

    @Override
    public List<PaymentResponse> getByBill(Long billId) {
        Bill bill = billRepository.findById(billId)
                .orElseThrow(() -> new ResourceNotFoundException("Bill not found"));
        return paymentRepository.findByBill(bill).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    private PaymentResponse mapToResponse(Payment p) {
        PaymentResponse response = new PaymentResponse();
        response.setPaymentId(p.getPaymentId());
        response.setBillId(p.getBill().getBillId());
        response.setPatientName(p.getBill().getPatient().getFullName());
        response.setAmount(p.getAmount());
        response.setPaymentMode(p.getPaymentMode().name());
        response.setTransactionReference(p.getTransactionReference());
        response.setPaidAt(p.getPaidAt());
        return response;
    }
}
