package com.hospital.ControleHospital.domain.relatorio;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.domain.Quarto;

public class QuartoPacienteResponse {

    private Quarto quarto;
    private Paciente paciente;

    public QuartoPacienteResponse(Quarto quarto, Paciente paciente) {
        this.quarto = quarto;
        this.paciente = paciente;
    }


    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    @Override
    public String toString() {
        return "QuartoPacienteResponse{" +
                "quarto=" + quarto +
                ", paciente=" + paciente +
                '}';
    }
}
