package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import java.time.LocalDateTime;

public class HistoricoLeitoResponseDto {

    private String codigoLeito;
    private String nomePaciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public HistoricoLeitoResponseDto(String codigoLeito, String nomePaciente, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
        this.codigoLeito = codigoLeito;
        this.nomePaciente = nomePaciente;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }

    public String getCodigoLeito() {
        return codigoLeito;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public LocalDateTime getDataAlta() {
        return dataAlta;
    }

    @Override
    public String toString() {
        return "HistoricoLeitoResponseDto{" +
                "codigoLeito='" + codigoLeito + '\'' +
                ", nomePaciente='" + nomePaciente + '\'' +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
