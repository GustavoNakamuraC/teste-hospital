package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.entrypoint.dto.AlaDto;
import com.hospital.ControleHospital.infrastructure.entity.AlaEntity;

public class AlaMapper {

    public static Ala dtoParaDomain(AlaDto dto) {
        return new Ala(
                dto.getId(),
                dto.getEspecialidade(),
                HospitalMapper.dtoParaDomain(dto.getHospital())
        );
    }

    public static AlaDto domainParaDto(Ala domain) {
        return new AlaDto(
                domain.getId(),
                domain.getEspecialidade(),
                HospitalMapper.domainParaDto(domain.getHospital())
        );
    }

    public static AlaEntity domainParaEntity(Ala domain) {
        return new AlaEntity(
                domain.getId(),
                domain.getEspecialidade(),
                HospitalMapper.domainParaEntity(domain.getHospital())
        );
    }

    public static Ala entityParaDomain(AlaEntity entity) {
        return new Ala(
                entity.getId(),
                entity.getEspecialidade(),
                HospitalMapper.entityParaDomain(entity.getHospital())
        );
    }
}
