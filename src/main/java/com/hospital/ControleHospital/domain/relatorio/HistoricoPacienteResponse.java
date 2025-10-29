package com.hospital.ControleHospital.domain.relatorio;

import java.time.LocalDateTime;

public class HistoricoPacienteResponse {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public HistoricoPacienteResponse(String nomePaciente, String alaEspecialidade, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
        this.nomePaciente = nomePaciente;
        this.alaEspecialidade = alaEspecialidade;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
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

    public LocalDateTime getDataAlta() {
        return dataAlta;
    }

    public void setDataAlta(LocalDateTime dataAlta) {
        this.dataAlta = dataAlta;
    }

    @Override
    public String toString() {
        return "HistoricoPacienteResponse{" +
                "nomePaciente='" + nomePaciente + '\'' +
                ", alaEspecialidade='" + alaEspecialidade + '\'' +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
