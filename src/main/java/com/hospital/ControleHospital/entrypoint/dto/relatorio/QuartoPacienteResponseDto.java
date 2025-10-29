package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import com.hospital.ControleHospital.entrypoint.dto.PacienteDto;
import com.hospital.ControleHospital.entrypoint.dto.QuartoDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class QuartoPacienteResponseDto {

    private PacienteDto paciente;
    private QuartoDto quarto;
}
