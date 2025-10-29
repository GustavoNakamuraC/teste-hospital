package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class QuartoEspecialidadeResponseDto {

    private String especialidade;
    private int qtdLivres;
    private int qtdOcupados;
    private int totalQuartos;
}
