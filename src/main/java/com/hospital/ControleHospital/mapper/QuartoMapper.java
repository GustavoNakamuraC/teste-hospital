package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Quarto;
import com.hospital.ControleHospital.infrastructure.entity.QuartoEntity;

public class QuartoMapper {

    public static QuartoEntity domainParaEntity(Quarto domain){
        return new QuartoEntity(
                domain.getId(),
                domain.getCodigo(),
                domain.getStatus(),
                AlaMapper.domainParaEntity(domain.getAla())
        );
    }

    public static Quarto entityParaDomain(QuartoEntity entity){
        return new Quarto(
                entity.getId(),
                entity.getCodigo(),
                entity.getStatus(),
                AlaMapper.entityParaDomain(entity.getAla())
        );
    }
}
