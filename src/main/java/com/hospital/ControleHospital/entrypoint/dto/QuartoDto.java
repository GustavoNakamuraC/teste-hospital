package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.Status;

public class QuartoDto {

    private Long id;
    private String codigo;
    private Status status;
    private AlaDto ala;

    public QuartoDto(Long id, String codigo, Status status, AlaDto ala) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.ala = ala;
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public Status getStatus() {
        return status;
    }

    public AlaDto getAla() {
        return ala;
    }

    @Override
    public String toString() {
        return "QuartoDto{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status=" + status +
                ", ala=" + ala +
                '}';
    }
}
