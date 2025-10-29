package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import java.time.LocalDateTime;

public class HistoricoPacienteResponseDto {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public HistoricoPacienteResponseDto(String nomePaciente, String alaEspecialidade, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
        this.nomePaciente = nomePaciente;
        this.alaEspecialidade = alaEspecialidade;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }


    public String getNomePaciente() {
        return nomePaciente;
    }

    public String getAlaEspecialidade() {
        return alaEspecialidade;
    }

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public LocalDateTime getDataAlta() {
        return dataAlta;
    }

    @Override
    public String toString() {
        return "HistoricoPacienteResponseDto{" +
                "nomePaciente='" + nomePaciente + '\'' +
                ", alaEspecialidade='" + alaEspecialidade + '\'' +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
