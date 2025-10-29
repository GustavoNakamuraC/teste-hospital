package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.infrastructure.entity.LogInternacaoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.LogInternacaoRepository;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class LogInternacaoDataProvider {

    @Autowired
    private LogInternacaoRepository repository;

    public LogInternacao salvar(LogInternacao logInternacao) {

        LogInternacaoEntity logInternacaoEntity = LogInternacaoMapper.domainParaEntity(logInternacao);

        try {
            logInternacaoEntity = repository.save(logInternacaoEntity);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao salvar Log de Internação");
        }

        return LogInternacaoMapper.entityParaDomain(logInternacaoEntity);
    }

    public Optional<LogInternacao> consultarPorPacienteIdSemAlta(Long idPaciente) {

        Optional<LogInternacaoEntity> logInternacaoOptional;

        try {
            logInternacaoOptional = repository.findByPacienteIdAndDataAltaIsNull(idPaciente);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar leito ocupado por paciente.");
        }

        return logInternacaoOptional.map(LogInternacaoMapper::entityParaDomain);
    }

    public List<LogInternacao> consultarTodosLogsPorPaciente(Long idPaciente) {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByPacienteId(idPaciente);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar todos logs por paciente.");
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }

    public List<LogInternacao> consultarTodosLogsPorLeito(Long idLeito) {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByLeitoId(idLeito);
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar todos logs por leito.");
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }

    public List<LogInternacao> consultarTodosInternados() {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByDataAltaIsNull();
        } catch (Exception e) {
            throw new DataProviderException("Erro ao consultar todos pacientes internados.");
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }
}

