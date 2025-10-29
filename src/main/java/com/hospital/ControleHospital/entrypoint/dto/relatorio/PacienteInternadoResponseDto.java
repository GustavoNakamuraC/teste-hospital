package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import java.time.LocalDateTime;

public class PacienteInternadoResponseDto {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private int qtdDiasInternamento;

    public PacienteInternadoResponseDto(String nome, String alaEspecialidade, LocalDateTime dataInternamento, int qtdDiasInternamento) {
        this.nomePaciente = nome;
        this.alaEspecialidade = alaEspecialidade;
        this.dataInternamento = dataInternamento;
        this.qtdDiasInternamento = qtdDiasInternamento;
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

    public int getQtdDiasInternamento() {
        return qtdDiasInternamento;
    }

    @Override
    public String toString() {
        return "PacienteInternadoDto{" +
                "nome='" + nomePaciente + '\'' +
                ", alaEspecialidade='" + alaEspecialidade + '\'' +
                ", dataInternamento=" + dataInternamento +
                ", qtdDiasInternamento=" + qtdDiasInternamento +
                '}';
    }
}
