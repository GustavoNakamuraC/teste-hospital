package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Medico;
import com.hospital.ControleHospital.infrastructure.entity.MedicoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.MedicoRepository;
import com.hospital.ControleHospital.mapper.MedicoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class MedicoDataProvider {

    private final MedicoRepository repository;

    public Medico salvar(Medico novoMedico) {

        MedicoEntity medicoEntity = MedicoMapper.domainParaEntity(novoMedico);

        try {
            medicoEntity = repository.save(medicoEntity);
        } catch (Exception e) {
            log.error("Erro ao salvar medico: {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar medico.", e);
        }

        return MedicoMapper.entityParaDomain(medicoEntity);
    }

    public Optional<Medico> consultarPorCrm(String crm) {

        Optional<MedicoEntity> medicoEntity;

        try {
            medicoEntity = repository.findByCrm(crm);
        } catch (Exception e) {
            log.error("Erro ao consultar medico por CRM: {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar medico por CRM", e);
        }

        return medicoEntity.map(MedicoMapper::entityParaDomain);
    }

    public Optional<Medico> consultarPorId(Long idMedico) {

        Optional<MedicoEntity> medicoEntity;

        try {
            medicoEntity = repository.findById(idMedico);
        } catch (Exception e) {
            log.error("Erro ao consultar medico por ID: {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar medico por ID", e);
        }

        return medicoEntity.map(MedicoMapper::entityParaDomain);
    }
}
