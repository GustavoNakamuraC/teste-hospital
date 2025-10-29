package com.hospital.ControleHospital.entrypoint.dto;

public class LogInternacaoRequestDto {

    private Long idPaciente;
    private String alaEspecialidade;

    public LogInternacaoRequestDto(Long idPaciente, String alaEspecialidade) {
        this.idPaciente = idPaciente;
        this.alaEspecialidade = alaEspecialidade;
    }


    public Long getIdPaciente() {
        return idPaciente;
    }

    public String getAlaEspecialidade() {
        return alaEspecialidade;
    }

    @Override
    public String toString() {
        return "LogInternacaoRequestDto{" +
                "idPaciente=" + idPaciente +
                ", alaEspecialidade='" + alaEspecialidade + '\'' +
                '}';
    }
}
