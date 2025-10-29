package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LogInternacaoNaoEncontradoException;
import com.hospital.ControleHospital.application.exception.PacienteInternadoException;
import com.hospital.ControleHospital.domain.LogInternacao;
import com.hospital.ControleHospital.infrastructure.dataprovider.LogInternacaoDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LogInternacaoService {

    @Autowired
    private LogInternacaoDataProvider dataprovider;

    public LogInternacao cadastrarLog(LogInternacao novoLogInternacao) {
        return dataprovider.salvar(novoLogInternacao);
    }

    public LogInternacao consultarLogPorPacienteId(Long idPaciente) {

        Optional<LogInternacao> logOptional = dataprovider.consultarPorPacienteIdSemAlta(idPaciente);

        if (logOptional.isEmpty()) {
            throw new LogInternacaoNaoEncontradoException("Log de internacao não encontrado por paciente");
        }

        return logOptional.get();
    }

    public void consultarPacienteInternado(Long idPaciente) {
        Optional<LogInternacao> pacienteInternado = dataprovider.consultarPorPacienteIdSemAlta(idPaciente);

        if (pacienteInternado.isPresent()) {
            throw new PacienteInternadoException("Paciente já está internado");
        }
    }

    public List<LogInternacao> consultarTodosLogsPorPaciente(Long idPaciente) {
        return dataprovider.consultarTodosLogsPorPaciente(idPaciente);
    }

    public List<LogInternacao> consultarTodosLogsPorLeito(Long idLeito) {
        return dataprovider.consultarTodosLogsPorLeito(idLeito);
    }

    public List<LogInternacao> consultarTodosInternados() {
        return dataprovider.consultarTodosInternados();
    }
}
