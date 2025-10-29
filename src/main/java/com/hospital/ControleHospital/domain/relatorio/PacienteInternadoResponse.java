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
public class PacienteInternadoResponse {

    private String nomePaciente;
    private String alaEspecialidade;
    private LocalDateTime dataInternamento;
    private int qtdDiasInternamento;

}
