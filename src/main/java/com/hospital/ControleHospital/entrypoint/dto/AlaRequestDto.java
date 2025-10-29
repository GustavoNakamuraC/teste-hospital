package com.hospital.ControleHospital.entrypoint.dto;

public class AlaRequestDto {

    private String especialidade;
    private HospitalDto hospital;
    private Integer qtdQuartos;
    private Integer qtdLeitos;

    public AlaRequestDto(String especialidade, HospitalDto hospital, Integer qtdQuartos, Integer qtdLeitos) {
        this.especialidade = especialidade;
        this.hospital = hospital;
        this.qtdQuartos = qtdQuartos;
        this.qtdLeitos = qtdLeitos;
    }


    public String getEspecialidade() {
        return especialidade;
    }

    public HospitalDto getHospital() {
        return hospital;
    }

    public Integer getQtdQuartos() {
        return qtdQuartos;
    }

    public Integer getQtdLeitos() {
        return qtdLeitos;
    }

    @Override
    public String toString() {
        return "AlaRequestDto{" +
                "especialidade='" + especialidade + '\'' +
                ", hospital=" + hospital +
                ", qtdQuartos=" + qtdQuartos +
                ", qtdLeitos=" + qtdLeitos +
                '}';
    }
}
