package com.hospital.ControleHospital.domain.relatorio;

import java.time.LocalDateTime;

public class PacienteLocalInternadoResponse {

    String nomeHospital;
    String especialidade;
    String codigoQuarto;
    String nomePaciente;
    LocalDateTime dataHoraInternamento;

    public PacienteLocalInternadoResponse(String nomeHospital, String especialidade, String codigoQuarto, String nomePaciente, LocalDateTime dataHoraInternamento) {
        this.nomeHospital = nomeHospital;
        this.especialidade = especialidade;
        this.codigoQuarto = codigoQuarto;
        this.nomePaciente = nomePaciente;
        this.dataHoraInternamento = dataHoraInternamento;
    }

    public String getNomeHospital() {
        return nomeHospital;
    }

    public void setNomeHospital(String nomeHospital) {
        this.nomeHospital = nomeHospital;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getCodigoQuarto() {
        return codigoQuarto;
    }

    public void setCodigoQuarto(String codigoQuarto) {
        this.codigoQuarto = codigoQuarto;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public LocalDateTime getDataHoraInternamento() {
        return dataHoraInternamento;
    }

    public void setDataHoraInternamento(LocalDateTime dataHoraInternamento) {
        this.dataHoraInternamento = dataHoraInternamento;
    }

    @Override
    public String toString() {
        return "PacienteLocalInternadoResponse{" +
                "nomeHospital='" + nomeHospital + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", codigoQuarto='" + codigoQuarto + '\'' +
                ", nomePaciente='" + nomePaciente + '\'' +
                ", dataHoraInternamento=" + dataHoraInternamento +
                '}';
    }
}
