package com.hospital.ControleHospital.mapper.relatorio;

import com.hospital.ControleHospital.domain.relatorio.QuartoPacienteResponse;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoPacienteResponseDto;
import com.hospital.ControleHospital.mapper.PacienteMapper;
import com.hospital.ControleHospital.mapper.QuartoMapper;

public class QuartoPacienteResponseMapper {

    public static QuartoPacienteResponseDto domainParaDto(QuartoPacienteResponse domain) {

        return new QuartoPacienteResponseDto(
                PacienteMapper.domainParaDto(domain.getPaciente()),
                QuartoMapper.domainParaDto(domain.getQuarto())
        );
    }
}
