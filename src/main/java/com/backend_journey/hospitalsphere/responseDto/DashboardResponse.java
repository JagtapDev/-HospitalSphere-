package com.backend_journey.hospitalsphere.responseDto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DashboardResponse {

    // Patient counts
    private Long totalPatients;
    private Long totalAdmitted;
    private Long totalCritical;
    private Long totalDischarged;
    private Long totalOutpatient;

    // Doctor counts
    private Long availableDoctors;
    private Long totalSpecialists;
    private Long totalGeneralDoctors;

    // Bed counts
    private Long availableBeds;
    private Long occupiedBeds;
    private Long availableIcu;
    private Long availableGeneral;
    private Long availableDeluxe;

    // Appointment counts
    private Long todaysAppointments;
    private Long scheduledAppointments;

    // Visit counts
    private Long openVisits;
    private Long totalEmergencies;

    // Diagnosis counts
    private Long pendingTests;
    private Long inProgressTests;

    // Surgery counts
    private Long ongoingSurgeries;

    // Billing counts
    private Long pendingBills;
    private Long partialBills;
    private BigDecimal totalOutstandingAmount;

}
