package com.hospital.ControleHospital.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class LogInternacao {

    private Long id;
    private Leito leito;
    private Paciente paciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;
    private Medico medico;
}
