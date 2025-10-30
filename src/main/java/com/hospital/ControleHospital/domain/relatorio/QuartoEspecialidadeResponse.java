package com.hospital.ControleHospital.domain.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class QuartoEspecialidadeResponse {

    private String especialidade;
    private int qtdLivres;
    private int qtdOcupados;
    private int totalQuartos;
}
