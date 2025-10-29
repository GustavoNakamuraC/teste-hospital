package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.entity.HospitalEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.HospitalRepository;
import com.hospital.ControleHospital.mapper.HospitalMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class HospitalDataProvider {

    private final HospitalRepository repository;

    public Hospital salvar(Hospital hospital) {

        HospitalEntity hospitalEntity = HospitalMapper.domainParaEntity(hospital);

        try {
            hospitalEntity = repository.save(hospitalEntity);
        } catch (Exception ex) {
            log.error("Erro ao salvar hospital. {}", ex.getMessage());
            throw new DataProviderException("Erro ao salvar hospital.", ex);
        }

        return HospitalMapper.entityParaDomain(hospitalEntity);
    }

    public Optional<Hospital> consultarPorId(Long idHospital) {

        Optional<HospitalEntity> hospitalEntity;

        try {
            hospitalEntity = repository.findById(idHospital);
        } catch (Exception ex) {
            log.info("Erro ao consultar hospital por id: {}", ex.getMessage());
            throw new DataProviderException("Erro ao consultar hospital por id.", ex);
        }

        return hospitalEntity.map(HospitalMapper::entityParaDomain);
    }
}
