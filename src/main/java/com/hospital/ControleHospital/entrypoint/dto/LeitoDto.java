package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class LeitoDto {

    private Long id;
    private String codigo;
    private Status status;
    private QuartoDto quarto;
    private PacienteDto paciente;
}
