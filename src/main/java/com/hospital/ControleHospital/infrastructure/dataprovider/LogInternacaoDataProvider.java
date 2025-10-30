package com.hospital.ControleHospital.infrastructure.dataprovider;

import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.infrastructure.entity.LogInternacaoEntity;
import com.hospital.ControleHospital.infrastructure.exception.DataProviderException;
import com.hospital.ControleHospital.infrastructure.repository.LogInternacaoRepository;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class LogInternacaoDataProvider {

    private final LogInternacaoRepository repository;

    public LogInternacao salvar(LogInternacao logInternacao) {

        LogInternacaoEntity logInternacaoEntity = LogInternacaoMapper.domainParaEntity(logInternacao);

        try {
            logInternacaoEntity = repository.save(logInternacaoEntity);
        } catch (Exception e) {
            log.error("Erro ao salvar log. {}", e.getMessage());
            throw new DataProviderException("Erro ao salvar log de internação", e);
        }

        return LogInternacaoMapper.entityParaDomain(logInternacaoEntity);
    }

    public Optional<LogInternacao> consultarPorPacienteIdSemAlta(Long idPaciente) {

        Optional<LogInternacaoEntity> logInternacaoOptional;

        try {
            logInternacaoOptional = repository.findByPacienteIdAndDataAltaIsNull(idPaciente);
        } catch (Exception e) {
            log.error("Erro ao consultar leito ocupado por paciente. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar leito ocupado por paciente.", e);
        }

        return logInternacaoOptional.map(LogInternacaoMapper::entityParaDomain);
    }

    public List<LogInternacao> consultarTodosLogsPorPaciente(Long idPaciente) {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByPacienteId(idPaciente);
        } catch (Exception e) {
            log.error("Erro ao consultar todos logs por paciente. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar todos logs por paciente.", e);
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }

    public List<LogInternacao> consultarTodosLogsPorLeito(Long idLeito) {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByLeitoId(idLeito);
        } catch (Exception e) {
            log.error("Erro ao consultar todos logs por leito. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar todos logs por leito.", e);
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }

    public List<LogInternacao> consultarTodosInternados() {

        List<LogInternacaoEntity> logInternacao;

        try {
            logInternacao = repository.findAllByDataAltaIsNull();
        } catch (Exception e) {
            log.error("Erro ao consultar todos pacientes internados. {}", e.getMessage());
            throw new DataProviderException("Erro ao consultar todos pacientes internados.", e);
        }

        return logInternacao.stream().map(LogInternacaoMapper::entityParaDomain).toList();
    }
}

