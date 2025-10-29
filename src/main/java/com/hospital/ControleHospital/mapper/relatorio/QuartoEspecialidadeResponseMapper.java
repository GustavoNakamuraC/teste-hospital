package com.hospital.ControleHospital.mapper.relatorio;

import com.hospital.ControleHospital.domain.relatorio.QuartoEspecialidadeResponse;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoEspecialidadeResponseDto;

public class QuartoEspecialidadeResponseMapper {

    public static QuartoEspecialidadeResponseDto domainParaDto(QuartoEspecialidadeResponse domain) {
        return new QuartoEspecialidadeResponseDto(
                domain.getEspecialidade(),
                domain.getQtdLivres(),
                domain.getQtdOcupados(),
                domain.getTotalQuartos()
        );
    }
}
