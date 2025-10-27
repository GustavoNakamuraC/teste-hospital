package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.entity.HospitalEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.HospitalRepository;
import com.hospital.ControleHospital.mapper.HospitalMapper;
import org.apache.logging.slf4j.SLF4JLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class HospitalDataProvider {

    @Autowired
    private HospitalRepository repository;

    public Hospital salvar(Hospital hospital) {
        HospitalEntity hospitalEntity = HospitalMapper.domainParaEntity(hospital);

        try {
            hospitalEntity = repository.save(hospitalEntity);
        } catch (Exception ex) {
            System.out.println("Erro ao salvar hospital: " + ex.getMessage());
            throw new DataProviderException(ex.getMessage());
        }

        return HospitalMapper.entityParaDomain(hospitalEntity);
    }

    public Optional<Hospital> consultarPorId(Long id) {
        Optional<HospitalEntity> hospitalEntity;

        try {
            hospitalEntity = repository.findById(id);
        } catch (Exception ex) {
            System.out.println("Erro ao consultar hospital por id: " + ex.getMessage());
            throw new DataProviderException(ex.getMessage());
        }

        return hospitalEntity.map(HospitalMapper::entityParaDomain);
    }
}
