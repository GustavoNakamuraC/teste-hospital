package com.hospital.ControleHospital.mapper.relatorio;

import com.hospital.ControleHospital.domain.relatorio.PacienteInternadoResponse;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.PacienteInternadoResponseDto;

public class PacienteInternadoResponseMapper {

    public static PacienteInternadoResponseDto domainParaDto(PacienteInternadoResponse domain) {

        return new PacienteInternadoResponseDto(
                domain.getNomePaciente(),
                domain.getAlaEspecialidade(),
                domain.getDataInternamento(),
                domain.getQtdDiasInternamento()
        );
    }
}
