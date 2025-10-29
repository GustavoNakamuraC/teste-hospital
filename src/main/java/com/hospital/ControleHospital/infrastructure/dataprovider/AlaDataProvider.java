package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.infrastructure.entity.AlaEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.AlaRepository;
import com.hospital.ControleHospital.mapper.AlaMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AlaDataProvider {

    private final AlaRepository repository;

    public Ala salvar(Ala novaAla) {

        AlaEntity alaEntity = AlaMapper.domainParaEntity(novaAla);

        try {
            alaEntity = repository.save(alaEntity);
        } catch (Exception e) {
            log.error("Erro ao salvar ala. {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar ala.", e);
        }

        return AlaMapper.entityParaDomain(alaEntity);
    }
}
