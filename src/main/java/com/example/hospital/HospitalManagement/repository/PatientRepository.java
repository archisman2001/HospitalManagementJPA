package com.example.hospital.HospitalManagement.repository;

import com.example.hospital.HospitalManagement.dto.BloodGroupCountResponseDto;
import com.example.hospital.HospitalManagement.entity.Patient;
import com.example.hospital.HospitalManagement.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    Patient findByName(String name);
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String Email);
    List<Patient> findByNameContainingOrderByIdDesc(String name);

    @Query("SELECT p FROM Patient p where p.bloodGroup=?1 order by id desc")
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p FROM Patient p where p.birthDate>:birthDate")
    List<Patient> findByBirthAfter(@Param("birthDate") LocalDate birthDate);

    @Query("SELECT p.bloodGroup, Count(p) from Patient p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

    //Above query Using Projection (It doesn't work on Native Query)
    @Query("SELECT new com.example.hospital.HospitalManagement.dto.BloodGroupCountResponseDto(p.bloodGroup, Count(p)) from Patient p group by p.bloodGroup")
    List<BloodGroupCountResponseDto> countEachBloodGroupType2();

    @Query(value="select * from patient_tbl", nativeQuery = true)
//    List<Patient> findAllPatient();
    Page<Patient> findAllPatient(Pageable pageable);

    @Transactional
    @Modifying
    @Query("UPDATE Patient p SET p.name=:name where p.id=:id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);
}
