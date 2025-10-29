package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.entity.PacienteEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.PacienteRepository;
import com.hospital.ControleHospital.mapper.PacienteMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PacienteDataProvider {

    private static final Logger log = LoggerFactory.getLogger(PacienteDataProvider.class);

    @Autowired
    private PacienteRepository repository;

    public Paciente salvar(Paciente paciente){

        PacienteEntity pacienteEntity = PacienteMapper.domainParaEntity(paciente);

        try {
            pacienteEntity = repository.save(pacienteEntity);
        } catch (Exception e) {
            log.error("Erro ao salvar paciente: {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar paciente.", e);
        }

        return PacienteMapper.entityParaDomain(pacienteEntity);
    }

    public Optional<Paciente> consultarPorId(Long idPaciente) {

        Optional<PacienteEntity> optionalPacienteEntity;

        try {
            optionalPacienteEntity = repository.findById(idPaciente);
        } catch (Exception e) {
            log.error("Erro ao consultar paciente: {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar paciente", e);
        }

        return optionalPacienteEntity.map(PacienteMapper::entityParaDomain);
    }
}
