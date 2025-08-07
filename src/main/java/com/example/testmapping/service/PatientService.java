package com.example.testmapping.service;


import com.example.testmapping.entity.Patient;
import com.example.testmapping.dto.PatientDTO;
import com.example.testmapping.mapper.PatientMapper;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientMapper patientMapper;

    public PatientService(PatientMapper patientMapper) {
        this.patientMapper = patientMapper;
    }

    public PatientDTO convertirPatientVersDTO(Patient patient) {
        return patientMapper.toDto(patient);
    }
}

