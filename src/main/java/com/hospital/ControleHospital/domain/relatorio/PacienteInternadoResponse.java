package com.hospital.ControleHospital.domain.relatorio;

import java.time.LocalDateTime;

public class PacienteInternadoResponse {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private int qtdDiasInternamento;

    public PacienteInternadoResponse(String nome, String alaEspecialidade, LocalDateTime dataInternamento, int qtdDiasInternamento) {
        this.nomePaciente = nome;
        this.alaEspecialidade = alaEspecialidade;
        this.dataInternamento = dataInternamento;
        this.qtdDiasInternamento = qtdDiasInternamento;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getAlaEspecialidade() {
        return alaEspecialidade;
    }

    public void setAlaEspecialidade(String alaEspecialidade) {
        this.alaEspecialidade = alaEspecialidade;
    }

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public void setDataInternamento(LocalDateTime dataInternamento) {
        this.dataInternamento = dataInternamento;
    }

    public int getQtdDiasInternamento() {
        return qtdDiasInternamento;
    }

    public void setQtdDiasInternamento(int qtdDiasInternamento) {
        this.qtdDiasInternamento = qtdDiasInternamento;
    }

    @Override
    public String toString() {
        return "PacienteInternadoResponse{" +
                "nome='" + nomePaciente + '\'' +
                ", alaEspecialidade='" + alaEspecialidade + '\'' +
                ", dataInternamento=" + dataInternamento +
                ", qtdDiasInternamento=" + qtdDiasInternamento +
                '}';
    }
}
