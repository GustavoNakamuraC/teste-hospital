package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Exame;
import com.hospital.ControleHospital.infrastructure.entity.ExameEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.ExameRepository;
import com.hospital.ControleHospital.mapper.ExameMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@RequiredArgsConstructor
@Component
@Slf4j
public class ExameDataProvider {

    private final ExameRepository repository;

    public Exame salvar(Exame exame) {

        ExameEntity exameEntity = ExameMapper.domainParaEntity(exame);

        try {
            exameEntity = repository.save(exameEntity);
        } catch (Exception ex) {
            log.error("Erro ao salvar exame: {}", ex.getMessage());
            throw new DataProviderException("Erro ao salvar exame", ex);
        }

        return ExameMapper.entityParaDomain(exameEntity);
    }

    public Optional<Exame> consultarPorPacienteIdAndDataHora(Long idPaciente, LocalDateTime dataHora) {

        Optional<ExameEntity> exameEntity;

        try {
            exameEntity = repository.findByPacienteIdAndDataHora(idPaciente, dataHora);
        } catch (Exception ex) {
            log.error("Erro ao consultar exame por data e hora: {}", ex.getMessage());
            throw new DataProviderException("Erro ao consultar exame por data e hora", ex);
        }

        return exameEntity.map(ExameMapper::entityParaDomain);
    }
}
