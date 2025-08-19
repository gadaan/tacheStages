package com.example.testmapping.mapper;

import com.example.testmapping.entity.Patient;
import com.example.testmapping.dto.PatientDTO;

public interface PatientMapper {
    PatientDTO toDto(Patient patient);
}
