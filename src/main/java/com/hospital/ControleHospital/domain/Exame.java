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
public class Exame {

    private Long id;
    private LocalDateTime dataHora;
    private String nomeExame;
    private TipoExame tipoExame;
    private Paciente paciente;
    private Medico medicoSolicitante;
    private StatusExame status;
}
