package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.entity.PacienteEntity;

public class PacienteMapper {
    public static PacienteEntity domainParaEntity(Paciente domain) {
        return new PacienteEntity(
                domain.getId(),
                domain.getNome()
        );
    }

    public static Paciente entityParaDomain(PacienteEntity entity) {
        return new Paciente(
                entity.getId(),
                entity.getNome()
        );
    }
}
