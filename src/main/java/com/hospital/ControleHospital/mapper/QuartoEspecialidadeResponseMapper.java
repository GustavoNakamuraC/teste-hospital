package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.QuartoEspecialidadeResponse;
import com.hospital.ControleHospital.entrypoint.dto.QuartoEspecialidadeResponseDto;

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
