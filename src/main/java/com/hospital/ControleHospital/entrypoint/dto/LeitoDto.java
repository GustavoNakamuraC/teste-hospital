package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.Status;

public class LeitoDto {

    private Long id;
    private String codigo;
    private Status status;
    private QuartoDto quarto;
    private PacienteDto paciente;

    public LeitoDto(Long id, String codigo, Status status, QuartoDto quarto, PacienteDto paciente) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.quarto = quarto;
        this.paciente = paciente;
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

    public QuartoDto getQuarto() {
        return quarto;
    }

    public PacienteDto getPaciente() {
        return paciente;
    }

    @Override
    public String toString() {
        return "LeitoDto{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status=" + status +
                ", quarto=" + quarto +
                ", paciente=" + paciente +
                '}';
    }
}
