package com.hospital.ControleHospital.domain.relatorio;

public class QuartoEspecialidadeResponse {

    private String especialidade;
    private int qtdLivres;
    private int qtdOcupados;
    private int totalQuartos;

    public QuartoEspecialidadeResponse(String especialidade, int qtdLivres, int qtdOcupados, int totalQuartos) {
        this.especialidade = especialidade;
        this.qtdLivres = qtdLivres;
        this.qtdOcupados = qtdOcupados;
        this.totalQuartos = totalQuartos;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public int getQtdLivres() {
        return qtdLivres;
    }

    public void setQtdLivres(int qtdLivres) {
        this.qtdLivres = qtdLivres;
    }

    public int getQtdOcupados() {
        return qtdOcupados;
    }

    public void setQtdOcupados(int qtdOcupados) {
        this.qtdOcupados = qtdOcupados;
    }

    public int getTotalQuartos() {
        return totalQuartos;
    }

    public void setTotalQuartos(int totalQuartos) {
        this.totalQuartos = totalQuartos;
    }
}
