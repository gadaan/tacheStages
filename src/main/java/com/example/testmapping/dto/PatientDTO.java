package com.example.testmapping.dto;

public class PatientDTO {
    private String nomComplet;

    public PatientDTO() {}

    public PatientDTO(String nomComplet) {
        this.nomComplet = nomComplet;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public void setNomComplet(String nomComplet) {
        this.nomComplet = nomComplet;
    }
}

