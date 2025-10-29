package com.hospital.ControleHospital.entrypoint.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class LogInternacaoDto {

    private Long id;
    private LeitoDto leito;
    private PacienteDto paciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public LogInternacaoDto(Long id, LeitoDto leito, PacienteDto paciente, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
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

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public LocalDateTime getDataAlta() {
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
