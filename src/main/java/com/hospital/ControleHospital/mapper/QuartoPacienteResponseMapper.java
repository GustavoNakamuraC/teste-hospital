package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.QuartoPacienteResponse;
import com.hospital.ControleHospital.entrypoint.dto.QuartoPacienteResponseDto;

public class QuartoPacienteResponseMapper {

    public static QuartoPacienteResponseDto domainParaDto(QuartoPacienteResponse domain) {

        return new QuartoPacienteResponseDto(
                PacienteMapper.domainParaDto(domain.getPaciente()),
                QuartoMapper.domainParaDto(domain.getQuarto())
        );
    }
}
