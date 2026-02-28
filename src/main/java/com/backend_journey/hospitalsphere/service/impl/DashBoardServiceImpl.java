package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.enumPack.*;
import com.backend_journey.hospitalsphere.repo.*;
import com.backend_journey.hospitalsphere.responseDto.DashboardResponse;
import com.backend_journey.hospitalsphere.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class DashBoardServiceImpl implements DashboardService {


    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final BedRepository bedRepository;
    private final AppointmentRepository appointmentRepository;
    private final VisitRepository visitRepository;
    private final DiagnosisRequestRepository diagnosisRequestRepository;
    private final SurgeryRepository surgeryRepository;
    private final BillRepository billRepository;

    @Override
    public DashboardResponse getDashboardSummary() {
        DashboardResponse response = new DashboardResponse();

        // Patient counts
        response.setTotalPatients(patientRepository.count());
        response.setTotalAdmitted(patientRepository.countByStatus(PatientStatus.ADMITTED));
        response.setTotalCritical(patientRepository.countByStatus(PatientStatus.CRITICAL));
        response.setTotalDischarged(patientRepository.countByStatus(PatientStatus.DISCHARGED));
        response.setTotalOutpatient(patientRepository.countByStatus(PatientStatus.OUTPATIENT));

        // Doctor counts
        response.setAvailableDoctors(doctorRepository.countByAvailable(true));
        response.setTotalSpecialists(doctorRepository.countByDoctorType(DoctorType.SPECIALIST));
        response.setTotalGeneralDoctors(doctorRepository.countByDoctorType(DoctorType.GENERAL));

        // Bed counts
        response.setAvailableBeds(bedRepository.countByIsOccupied(false));
        response.setOccupiedBeds(bedRepository.countByIsOccupied(true));
        response.setAvailableIcu(bedRepository.countByBedTypeAndIsOccupied(BedType.ICU, false));
        response.setAvailableGeneral(bedRepository.countByBedTypeAndIsOccupied(BedType.GENERAL, false));
        response.setAvailableDeluxe(bedRepository.countByBedTypeAndIsOccupied(BedType.DELUXE, false));

        // Appointment counts
        response.setTodaysAppointments(appointmentRepository.countTodaysAppointments());
        response.setScheduledAppointments(appointmentRepository.countByStatus(AppointmentStatus.SCHEDULED));

        // Visit counts
        response.setOpenVisits(visitRepository.countByStatus(VisitStatus.OPEN));
        response.setTotalEmergencies(visitRepository.countByVisitType(VisitType.EMERGENCY));

        // Diagnosis counts
        response.setPendingTests(diagnosisRequestRepository.countByStatus(DiagnosisStatus.PENDING));
        response.setInProgressTests(diagnosisRequestRepository.countByStatus(DiagnosisStatus.IN_PROGRESS));

        // Surgery counts
        response.setOngoingSurgeries(surgeryRepository.countByOutcome(SurgeryOutcome.IN_PROGRESS));

        // Billing counts
        response.setPendingBills(billRepository.countByStatus(BillStatus.PENDING));
        response.setPartialBills(billRepository.countByStatus(BillStatus.PARTIAL));
        response.setTotalOutstandingAmount(billRepository.getTotalOutstandingAmount());

        return response;
    }
}