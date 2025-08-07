package com.example.testmapping.controller;

import com.example.testmapping.entity.Patient;
import com.example.testmapping.dto.PatientDTO;
import com.example.testmapping.service.PatientService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientController {


    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping("/test")
    public PatientDTO testMapping() {
        Patient patient = new Patient(1L, "Mohamed");
        return patientService.convertirPatientVersDTO(patient);
    }