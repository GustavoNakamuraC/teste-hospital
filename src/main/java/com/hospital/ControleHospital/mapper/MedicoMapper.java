package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Medico;
import com.hospital.ControleHospital.entrypoint.dto.MedicoDto;
import com.hospital.ControleHospital.infrastructure.entity.MedicoEntity;

public class MedicoMapper {

    public static Medico dtoParaDomain(MedicoDto dto) {
        return new Medico(
                dto.getId(),
                dto.getNome(),
                dto.getCrm(),
                dto.getEspecialidade()
        );
    }

    public static MedicoDto domainParaDto(Medico domain) {
        return new MedicoDto(
                domain.getId(),
                domain.getNome(),
                domain.getCrm(),
                domain.getEspecialidade()
        );
    }

    public static MedicoEntity domainParaEntity(Medico domain) {
        return new MedicoEntity(
                domain.getId(),
                domain.getNome(),
                domain.getCrm(),
                domain.getEspecialidade()
        );
    }

    public static Medico entityParaDomain(MedicoEntity entity) {
        return new Medico(
                entity.getId(),
                entity.getNome(),
                entity.getCrm(),
                entity.getEspecialidade()
        );
    }
}

