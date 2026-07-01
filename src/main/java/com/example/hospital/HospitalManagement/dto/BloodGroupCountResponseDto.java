package com.example.hospital.HospitalManagement.dto;

import com.example.hospital.HospitalManagement.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@ToString
public class BloodGroupCountResponseDto {
    private BloodGroupType bloodGroup;
    private Long count;
}
