package com.hospital.ControleHospital.entrypoint.dto;

public class QuartoPacienteResponseDto {

    private PacienteDto paciente;
    private QuartoDto quarto;

    public QuartoPacienteResponseDto(PacienteDto paciente, QuartoDto quarto) {
        this.paciente = paciente;
        this.quarto = quarto;
    }


    public PacienteDto getPaciente() {
        return paciente;
    }

    public QuartoDto getQuarto() {
        return quarto;
    }

    @Override
    public String toString() {
        return "QuartoPacienteResponseDto{" +
                "paciente=" + paciente +
                ", quarto=" + quarto +
                '}';
    }
}
