package com.example.testmapping.mapper;

import com.example.testmapping.entity.Patient;
import com.example.testmapping.dto.PatientDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(source = "nom", target = "nomComplet")
    PatientDTO toDto(Patient patient);
}