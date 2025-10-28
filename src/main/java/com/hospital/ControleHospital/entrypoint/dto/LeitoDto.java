package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.Status;

public class LeitoDto {

    private Long id;
    private String codigo;
    private Status status;
    private QuartoDto quartoDto;
    private PacienteDto pacienteDto;

    public LeitoDto(Long id, String codigo, Status status, QuartoDto quartoDto, PacienteDto pacienteDto) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.quartoDto = quartoDto;
        this.pacienteDto = pacienteDto;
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

    public QuartoDto getQuartoDto() {
        return quartoDto;
    }

    public PacienteDto getPacienteDto() {
        return pacienteDto;
    }

    @Override
    public String toString() {
        return "LeitoDto{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status=" + status +
                ", quartoDto=" + quartoDto +
                ", pacienteDto=" + pacienteDto +
                '}';
    }
}
