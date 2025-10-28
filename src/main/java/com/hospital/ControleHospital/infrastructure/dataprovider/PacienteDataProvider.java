package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.entity.PacienteEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.PacienteRepository;
import com.hospital.ControleHospital.mapper.PacienteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PacienteDataProvider {

    @Autowired
    private PacienteRepository repository;

    public Paciente salvar(Paciente paciente){
        PacienteEntity pacienteEntity = PacienteMapper.domainParaEntity(paciente);
        try {
            pacienteEntity = repository.save(pacienteEntity);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao salvar Paciente");
        }
        return PacienteMapper.entityParaDomain(pacienteEntity);
    }

    public Optional<Paciente> consultarPorId(Long id) {
        Optional<PacienteEntity> optionalPacienteEntity;
        try {
            optionalPacienteEntity = repository.findById(id);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar Paciente");
        }
        return optionalPacienteEntity.map(PacienteMapper::entityParaDomain);
    }
}
