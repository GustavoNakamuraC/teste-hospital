package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;

public class LeitoMapper {

    public static LeitoEntity domainParaEntity(Leito domain) {
        return new LeitoEntity(
                domain.getId(),
                domain.getCodigo(),
                domain.getStatus(),
                QuartoMapper.domainParaEntity(domain.getQuarto()),
                domain.getPaciente() != null ? PacienteMapper.domainParaEntity(domain.getPaciente()) : null
        );
    }

    public static Leito entityParaDomain(LeitoEntity entity) {
        return new Leito(
                entity.getId(),
                entity.getCodigo(),
                entity.getStatus(),
                QuartoMapper.entityParaDomain(entity.getQuarto()),
                entity.getPaciente() != null ? PacienteMapper.entityParaDomain(entity.getPaciente()) : null
        );
    }
}
