package com.example.hospital.HospitalManagement.service;

import com.example.hospital.HospitalManagement.entity.Patient;
import com.example.hospital.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(Long id){
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();
        //only 1 time db call and saves data in persistense layer with transactional annotation
        System.out.println(p1==p2);

        p1.setName("Preya");

        return p1;
    }
}
