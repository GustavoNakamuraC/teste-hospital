package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.infrastructure.entity.AlaEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.AlaRepository;
import com.hospital.ControleHospital.mapper.AlaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AlaDataProvider {

    @Autowired
    private AlaRepository repository;

    public Ala salvar(Ala novaAla) {

        AlaEntity alaEntity = AlaMapper.domainParaEntity(novaAla);

        try {
            alaEntity = repository.save(alaEntity);
        } catch (Exception e) {
            System.out.println("Erro ao salvar ala." + e.getMessage());
            throw new DataProviderException(e.getMessage());
        }

        return AlaMapper.entityParaDomain(alaEntity);
    }
}
