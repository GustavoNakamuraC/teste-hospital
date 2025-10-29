package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class PacienteLocalInternadoResponseDto {

    private String nomeHospital;
    private String especialidade;
    private String codigoQuarto;
    private String nomePaciente;
    private LocalDateTime dataHoraInternamento;
}
