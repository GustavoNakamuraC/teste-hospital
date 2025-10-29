package com.hospital.ControleHospital.entrypoint.dto;

public class QuartoResponseDto {

    private String alaEspecialidade;
    private String códigoQuarto;

    public QuartoResponseDto(String alaEspecialidade, String códigoQuarto) {
        this.alaEspecialidade = alaEspecialidade;
        this.códigoQuarto = códigoQuarto;
    }

    public String getAlaEspecialidade() {
        return alaEspecialidade;
    }

    public String getCódigoQuarto() {
        return códigoQuarto;
    }
}

