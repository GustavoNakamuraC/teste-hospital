package com.hospital.ControleHospital.entrypoint.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class LogInternacaoRequestDto {

    private Long idPaciente;
    private String alaEspecialidade;
    private Long idMedico;
}
