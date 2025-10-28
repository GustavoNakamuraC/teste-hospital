package com.hospital.ControleHospital.entrypoint.dto;

import java.time.LocalDate;

public class LogInternacaoDto {

    private Long id;
    private LeitoDto leito;
    private PacienteDto paciente;
    private LocalDate dataInternamento;
    private LocalDate dataAlta;

    public LogInternacaoDto(Long id, LeitoDto leito, PacienteDto paciente, LocalDate dataInternamento, LocalDate dataAlta) {
        this.id = id;
        this.leito = leito;
        this.paciente = paciente;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }


    public Long getId() {
        return id;
    }

    public LeitoDto getLeito() {
        return leito;
    }

    public PacienteDto getPaciente() {
        return paciente;
    }

    public LocalDate getDataInternamento() {
        return dataInternamento;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }

    @Override
    public String toString() {
        return "LogInternacaoDto{" +
                "id=" + id +
                ", leito=" + leito +
                ", paciente=" + paciente +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
