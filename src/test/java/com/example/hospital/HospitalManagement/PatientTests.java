package com.example.hospital.HospitalManagement;

import com.example.hospital.HospitalManagement.dto.BloodGroupCountResponseDto;
import com.example.hospital.HospitalManagement.entity.Patient;
import com.example.hospital.HospitalManagement.repository.PatientRepository;
import com.example.hospital.HospitalManagement.service.PatientService;
import com.example.hospital.HospitalManagement.type.BloodGroupType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList=patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){
//        Patient patient=patientService.getPatientById(1L);
//        System.out.println(patient);

        Patient patient=patientRepository.findByName("Aarav Sharma");
        System.out.println(patient);
//        List<Patient> patientDateEmail=patientRepository.findByBirthDateOrEmail(LocalDate.of(1995,8,20), "neha.iyer@example.com");
//        List<Patient> patientContain=patientRepository.findByNameContainingOrderByIdDesc("Di");
//        List<Patient> patientBlood=patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
        List<Patient> patientbirthAfter=patientRepository.findByBirthAfter(LocalDate.of(1991, 12, 1));

        for(Patient p: patientbirthAfter){
            System.out.println(p);
        }

        List<Object[]> countBlood=patientRepository.countEachBloodGroupType();
        for(Object[] obj:countBlood){
            System.out.println(obj[0]+" "+obj[1]);
        }

        //Above query Using Projection
        List<BloodGroupCountResponseDto> countBlood2=patientRepository.countEachBloodGroupType2();
        for(BloodGroupCountResponseDto obj:countBlood2){
            System.out.println(obj);
        }

//        List<Patient> patientAll=patientRepository.findAllPatient();
        Page<Patient> patientAll=patientRepository.findAllPatient(PageRequest.of(0, 2, Sort.by("name")));

        for(Patient p: patientAll){
            System.out.println(p);
        }

        int num=patientRepository.updateNameWithId("Diya Patel", 2L);
        System.out.println(num);
    }
}
