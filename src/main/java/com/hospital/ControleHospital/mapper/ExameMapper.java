package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Exame;
import com.hospital.ControleHospital.entrypoint.dto.ExameDto;
import com.hospital.ControleHospital.infrastructure.entity.ExameEntity;

public class ExameMapper {

    public static Exame dtoParaDomain(ExameDto dto) {
        return new Exame(
                dto.getId(),
                dto.getDataHora(),
                dto.getNomeExame(),
                dto.getTipoExame(),
                PacienteMapper.dtoParaDomain(dto.getPaciente()),
                MedicoMapper.dtoParaDomain(dto.getMedicoSolicitante()),
                dto.getStatus()
        );
    }

    public static ExameDto domainParaDto(Exame domain) {
        return new ExameDto(
                domain.getId(),
                domain.getDataHora(),
                domain.getNomeExame(),
                domain.getTipoExame(),
                PacienteMapper.domainParaDto(domain.getPaciente()),
                MedicoMapper.domainParaDto(domain.getMedicoSolicitante()),
                domain.getStatus()
        );
    }

    public static ExameEntity domainParaEntity(Exame domain) {
        return new ExameEntity(
                domain.getId(),
                domain.getDataHora(),
                domain.getNomeExame(),
                domain.getTipoExame(),
                PacienteMapper.domainParaEntity(domain.getPaciente()),
                MedicoMapper.domainParaEntity(domain.getMedicoSolicitante()),
                domain.getStatus()
        );
    }

    public static Exame entityParaDomain(ExameEntity entity) {
        return new Exame(
                entity.getId(),
                entity.getDataHora(),
                entity.getNomeExame(),
                entity.getTipoExame(),
                PacienteMapper.entityParaDomain(entity.getPaciente()),
                MedicoMapper.entityParaDomain(entity.getMedicoSolicitante()),
                entity.getStatus()
        );
    }
}
