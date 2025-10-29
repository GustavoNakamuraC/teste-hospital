package com.hospital.ControleHospital.mapper.relatorio;

import com.hospital.ControleHospital.domain.relatorio.HistoricoPacienteResponse;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.HistoricoPacienteResponseDto;

public class HistoricoPacienteResponseMapper {

    public static HistoricoPacienteResponseDto domainParaDto(HistoricoPacienteResponse domain) {

        return new HistoricoPacienteResponseDto(
                domain.getNomePaciente(),
                domain.getAlaEspecialidade(),
                domain.getDataInternamento(),
                domain.getDataAlta()
        );
    }
}
