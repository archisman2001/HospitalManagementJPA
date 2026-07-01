package com.example.hospital.HospitalManagement;

import com.example.hospital.HospitalManagement.entity.Appointment;
import com.example.hospital.HospitalManagement.entity.Insurance;
import com.example.hospital.HospitalManagement.entity.Patient;
import com.example.hospital.HospitalManagement.service.AppointmentService;
import com.example.hospital.HospitalManagement.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTests {
    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance(){
        Insurance insurance=Insurance.builder()
                .provider("HDFC_ERGO")
                .policyNumber("HDFC_1234")
                .validUntil(LocalDate.of(2030, 12,31))
                .build();
        Patient patient=insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);

        Patient removedPatient=insuranceService.disAssociateInsuFromPatient(patient.getId());
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment=Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 5, 20, 10, 30, 00))
                .reason("Diabetes")
                .build();
        Appointment newapp=appointmentService.createNewAppointment(appointment, 1L, 2L);

        //reassign appointment
        Appointment updatedAppointment=appointmentService.reAssignAppointment(newapp.getId(), 3L);
    }
}
