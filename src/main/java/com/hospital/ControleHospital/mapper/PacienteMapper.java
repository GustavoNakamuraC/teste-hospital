package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.entrypoint.dto.PacienteDto;
import com.hospital.ControleHospital.infrastructure.entity.PacienteEntity;

public class PacienteMapper {

    public  static Paciente dtoParaDomain(PacienteDto dto) {
        return new Paciente(
                dto.getId(),
                dto.getNome(),
                MedicoMapper.dtoParaDomain(dto.getMedico())
        );
    }

    public static PacienteDto domainParaDto(Paciente domain) {
        return new PacienteDto(
                domain.getId(),
                domain.getNome(),
                MedicoMapper.domainParaDto(domain.getMedico())
        );
    }

    public static PacienteEntity domainParaEntity(Paciente domain) {
        return new PacienteEntity(
                domain.getId(),
                domain.getNome(),
                MedicoMapper.domainParaEntity(domain.getMedico())
        );
    }

    public static Paciente entityParaDomain(PacienteEntity entity) {
        return new Paciente(
                entity.getId(),
                entity.getNome(),
                MedicoMapper.entityParaDomain(entity.getMedico())
        );
    }
}
