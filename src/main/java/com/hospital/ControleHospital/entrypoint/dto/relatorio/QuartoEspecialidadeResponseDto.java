package com.hospital.ControleHospital.entrypoint.dto.relatorio;

public class QuartoEspecialidadeResponseDto {

    private String especialidade;
    private int qtdLivres;
    private int qtdOcupados;
    private int totalQuartos;

    public QuartoEspecialidadeResponseDto(String especialidade, int qtdLivres, int qtdOcupados, int totalQuartos) {
        this.especialidade = especialidade;
        this.qtdLivres = qtdLivres;
        this.qtdOcupados = qtdOcupados;
        this.totalQuartos = totalQuartos;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public int getQtdLivres() {
        return qtdLivres;
    }

    public int getQtdOcupados() {
        return qtdOcupados;
    }

    public int getTotalQuartos() {
        return totalQuartos;
    }

    @Override
    public String toString() {
        return "QuartoEspecialidadeResponseDto{" +
                "especialidade='" + especialidade + '\'' +
                ", qtdLivres=" + qtdLivres +
                ", qtdOcupados=" + qtdOcupados +
                ", totalQuartos=" + totalQuartos +
                '}';
    }
}
