package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class PacienteInternadoResponseDto {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private int qtdDiasInternamento;
}
