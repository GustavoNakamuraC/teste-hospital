package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import java.time.LocalDateTime;

public class PacienteLocalInternadoResponseDto {

    String nomeHospital;
    String especialidade;
    String codigoQuarto;
    String nomePaciente;
    LocalDateTime dataHoraInternamento;

    public PacienteLocalInternadoResponseDto(String nomeHospital, String especialidade, String codigoQuarto, String nomePaciente, LocalDateTime dataHoraInternamento) {
        this.nomeHospital = nomeHospital;
        this.especialidade = especialidade;
        this.codigoQuarto = codigoQuarto;
        this.nomePaciente = nomePaciente;
        this.dataHoraInternamento = dataHoraInternamento;
    }

    public String getNomeHospital() {
        return nomeHospital;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public String getCodigoQuarto() {
        return codigoQuarto;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public LocalDateTime getDataHoraInternamento() {
        return dataHoraInternamento;
    }

    @Override
    public String toString() {
        return "PacienteLocalInternadoResponseDto{" +
                "nomeHospital='" + nomeHospital + '\'' +
                ", especialidade='" + especialidade + '\'' +
                ", codigoQuarto='" + codigoQuarto + '\'' +
                ", nomePaciente='" + nomePaciente + '\'' +
                ", dataHoraInternamento=" + dataHoraInternamento +
                '}';
    }
}
