package com.hospital.ControleHospital.entrypoint.dto;

public class AlaDto {

    private Long id;
    private String especialidade;
    private HospitalDto hospital;

    public AlaDto(Long id, String especialidade, HospitalDto hospital) {
        this.id = id;
        this.especialidade = especialidade;
        this.hospital = hospital;
    }


    public Long getId() {
        return id;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public HospitalDto getHospital() {
        return hospital;
    }

    @Override
    public String toString() {
        return "AlaDto{" +
                "id=" + id +
                ", especialidade='" + especialidade + '\'' +
                ", hospital_id=" + hospital.getId() +
                '}';
    }
}
