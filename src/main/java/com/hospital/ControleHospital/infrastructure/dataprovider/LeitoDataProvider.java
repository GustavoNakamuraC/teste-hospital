package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.infrastructure.entity.LeitoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.LeitoRepository;
import com.hospital.ControleHospital.mapper.LeitoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class LeitoDataProvider {

    @Autowired
    private LeitoRepository repository;

    public Leito salvar(Leito leito){
        LeitoEntity leitoEntity = LeitoMapper.domainParaEntity(leito);
        try {
            leitoEntity = repository.save(leitoEntity);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao salvar Leito");
        }
        return LeitoMapper.entityParaDomain(leitoEntity);
    }
}
