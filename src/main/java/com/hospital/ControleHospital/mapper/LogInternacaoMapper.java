package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.infrastructure.entity.LogInternacaoEntity;

public class LogInternacaoMapper {

    public static LogInternacao dtoParaDomain(LogInternacaoDto dto) {
        return new LogInternacao(
                dto.getId(),
                dto.getLeitoDto().stream().map(LeitoMapper::dtoParaDomain).toList(),
                dto.getPacienteDto().stream().map(PacienteMapper::dtoParaDomain).toList(),
                dto.getDataInternamento(),
                dto.getDataAlta()
        );
    }

    public static LogInternacaoDto domainParaDto(LogInternacao domain) {
        return new LogInternacaoDto(
                domain.getId(),
                domain.getLeito().stream().map(LeitoMapper::domainParaDto).toList(),
                domain.getPaciente().stream().map(PacienteMapper::domainParaDto).toList(),
                domain.getDataInternamento(),
                domain.getDataAlta()
        );
    }

    public static LogInternacaoEntity domainParaEntity(LogInternacao domain) {
        return new LogInternacaoEntity(
                domain.getId(),
                domain.getLeito().stream().map(LeitoMapper::domainParaEntity).toList(),
                domain.getPaciente().stream().map(PacienteMapper::domainParaEntity).toList(),
                domain.getDataInternamento(),
                domain.getDataAlta()
        );
    }

    public static LogInternacao entityParaDomain(LogInternacaoEntity entity) {
        return new LogInternacao(
                entity.getId(),
                entity.getLeito().stream().map(LeitoMapper::entityParaDomain).toList(),
                entity.getPaciente().stream().map(PacienteMapper::entityParaDomain).toList(),
                entity.getDataInternamento(),
                entity.getDataAlta()
        );
    }
}
