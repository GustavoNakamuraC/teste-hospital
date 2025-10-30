package com.hospital.ControleHospital.entrypoint.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class LogInternacaoDto {

    private Long id;
    private LeitoDto leito;
    private PacienteDto paciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;
    private MedicoDto medico;
}
