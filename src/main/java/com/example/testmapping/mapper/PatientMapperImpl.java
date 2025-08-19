package com.example.testmapping.mapper;

import com.example.testmapping.entity.Patient;
import com.example.testmapping.dto.PatientDTO;
import org.springframework.stereotype.Component;

@Component
public class PatientMapperImpl implements PatientMapper {

    @Override
    public PatientDTO toDto(Patient patient) {
        if (patient == null) {
            return null;
        }

        PatientDTO patientDTO = new PatientDTO();
        // Mapping manuel
        patientDTO.setNomComplet(patient.getNom());
        return patientDTO;
    }
}
