package com.hospital.ControleHospital.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class LogInternacao {

    private Long id;
    private Leito leito;
    private Paciente paciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public LogInternacao(Long id, Leito leito, Paciente paciente, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
        this.id = id;
        this.leito = leito;
        this.paciente = paciente;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Leito getLeito() {
        return leito;
    }

    public void setLeito(Leito leito) {
        this.leito = leito;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public void setDataInternamento(LocalDateTime dataInternamento) {
        this.dataInternamento = dataInternamento;
    }

    public LocalDateTime getDataAlta() {
        return dataAlta;
    }

    public void setDataAlta(LocalDateTime dataAlta) {
        this.dataAlta = dataAlta;
    }

    @Override
    public String toString() {
        return "LogInternacao{" +
                "id=" + id +
                ", leito=" + leito +
                ", paciente=" + paciente +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
