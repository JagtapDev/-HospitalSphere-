package com.backend_journey.hospitalsphere.service;

import com.backend_journey.hospitalsphere.enumPack.BillStatus;
import com.backend_journey.hospitalsphere.requestDto.BillRequest;
import com.backend_journey.hospitalsphere.responseDto.BillResponse;

import java.math.BigDecimal;
import java.util.List;

public interface BillService {
    BillResponse create(BillRequest request);
    BillResponse getById(Long id);
    List<BillResponse> getAll();
    List<BillResponse> getByPatient(Long patientId);
    List<BillResponse> getByStatus(BillStatus status);
    List<BillResponse> getUnpaidBills();
    BigDecimal getTotalOutstanding();
}
