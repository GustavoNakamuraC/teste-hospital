package com.hospital.ControleHospital.mapper;

import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.entrypoint.dto.HospitalDto;
import com.hospital.ControleHospital.infrastructure.entity.HospitalEntity;

public class HospitalMapper {

    public static Hospital dtoParaDomain(HospitalDto dto) {
        return new Hospital(
                dto.getId(),
                dto.getNome()
        );
    }

    public static HospitalDto  domainParaDto(Hospital domain) {
        return new HospitalDto(
                domain.getId(),
                domain.getNome()
        );
    }

    public static HospitalEntity domainParaEntity (Hospital domain) {
        return new HospitalEntity(
                domain.getId(),
                domain.getNome()
        );
    }

    public static Hospital entityParaDomain(HospitalEntity entity) {
        return new Hospital(
                entity.getId(),
                entity.getNome()
        );
    }
}
