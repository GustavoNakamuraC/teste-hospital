package com.hospital.ControleHospital.domain;

import java.time.LocalDate;
import java.util.List;

public class LogInternacao {
    private Long id;
    private List<Leito> leito;
    private List<Paciente> paciente;
    private LocalDate dataInternamento;
    private LocalDate dataAlta;

    public LogInternacao(Long id, List<Leito> leito, List<Paciente> paciente, LocalDate dataInternamento, LocalDate dataAlta) {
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

    public List<Leito> getLeito() {
        return leito;
    }

    public void setLeito(List<Leito> leito) {
        this.leito = leito;
    }

    public List<Paciente> getPaciente() {
        return paciente;
    }

    public void setPaciente(List<Paciente> paciente) {
        this.paciente = paciente;
    }

    public LocalDate getDataInternamento() {
        return dataInternamento;
    }

    public void setDataInternamento(LocalDate dataInternamento) {
        this.dataInternamento = dataInternamento;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }

    public void setDataAlta(LocalDate dataAlta) {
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
