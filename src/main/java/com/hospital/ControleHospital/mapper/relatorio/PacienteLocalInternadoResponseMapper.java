package com.hospital.ControleHospital.mapper.relatorio;

import com.hospital.ControleHospital.domain.relatorio.PacienteLocalInternadoResponse;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.PacienteLocalInternadoResponseDto;

public class PacienteLocalInternadoResponseMapper {

    public static PacienteLocalInternadoResponseDto domainParaDto(PacienteLocalInternadoResponse domain) {
        return new PacienteLocalInternadoResponseDto(
                domain.getNomeHospital(),
                domain.getEspecialidade(),
                domain.getCodigoQuarto(),
                domain.getNomePaciente(),
                domain.getDataHoraInternamento()
        );
    }
}
