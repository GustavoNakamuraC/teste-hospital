package com.hospital.ControleHospital.domain.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class PacienteLocalInternadoResponse {

    private String nomeHospital;
    private String especialidade;
    private String codigoQuarto;
    private String nomePaciente;
    private LocalDateTime dataHoraInternamento;
}
