package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.infrastructure.entity.LogInternacaoEntity;

public class LogInternacaoMapper {

    public static LogInternacao dtoParaDomain(LogInternacaoDto dto) {
        return new LogInternacao(
                dto.getId(),
                LeitoMapper.dtoParaDomain(dto.getLeito()),
                PacienteMapper.dtoParaDomain(dto.getPaciente()),
                dto.getDataInternamento(),
                dto.getDataAlta()
        );
    }

    public static LogInternacaoDto domainParaDto(LogInternacao domain) {
        return new LogInternacaoDto(
                domain.getId(),
                LeitoMapper.domainParaDto(domain.getLeito()),
                PacienteMapper.domainParaDto(domain.getPaciente()),
                domain.getDataInternamento(),
                domain.getDataAlta()
        );
    }

    public static LogInternacaoEntity domainParaEntity(LogInternacao domain) {
        return new LogInternacaoEntity(
                domain.getId(),
                LeitoMapper.domainParaEntity(domain.getLeito()),
                PacienteMapper.domainParaEntity(domain.getPaciente()),
                domain.getDataInternamento(),
                domain.getDataAlta()
        );
    }

    public static LogInternacao entityParaDomain(LogInternacaoEntity entity) {
        return new LogInternacao(
                entity.getId(),
                LeitoMapper.entityParaDomain(entity.getLeito()),
                PacienteMapper.entityParaDomain(entity.getPaciente()),
                entity.getDataInternamento(),
                entity.getDataAlta()
        );
    }
}
