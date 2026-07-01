package com.example.hospital.HospitalManagement.service;

import com.example.hospital.HospitalManagement.entity.Appointment;
import com.example.hospital.HospitalManagement.entity.Doctor;
import com.example.hospital.HospitalManagement.entity.Patient;
import com.example.hospital.HospitalManagement.repository.AppointmentRepository;
import com.example.hospital.HospitalManagement.repository.DoctorRepository;
import com.example.hospital.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public Appointment  createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Patient patient=patientRepository.findById(patientId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();

        if(appointment.getId()!=null)
            throw new IllegalArgumentException("Incorrect appointment");
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); //Bidirectional consistency
        doctor.getAppointments().add(appointment);  //Bidirectional consistency

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reAssignAppointment(Long appointmentId, Long doctorId){
        Appointment appointment=appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); //this will automatically call update, as transaction became dirty here

        doctor.getAppointments().add(appointment); //bidirectional consistency
        return  appointment;
    }
}
