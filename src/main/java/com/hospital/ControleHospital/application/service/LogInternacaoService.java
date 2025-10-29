package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LeitosIndisponiveisException;
import com.hospital.ControleHospital.application.exception.LogInternacaoNaoEncontradoException;
import com.hospital.ControleHospital.application.exception.PacienteInternadoException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LogInternacaoDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LogInternacaoService {

    private static final Logger log = LoggerFactory.getLogger(LogInternacaoService.class);

    @Autowired
    private LogInternacaoDataProvider dataprovider;

    @Autowired
    private LeitoService leitoService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private QuartoService quartoService;

    public LogInternacao internarPaciente(String alaEspecialidade, Long idPaciente) {
        log.info("Iniciando internacao paciente. Especialidade: {}, Id do paciente: {}", alaEspecialidade, idPaciente);

        consultarPacienteInternado(idPaciente);
        List<Leito> leitosDisponiveis = leitoService.consultarLeitosLivresPorEspecialidade(alaEspecialidade);

        if (leitosDisponiveis.isEmpty()){
            throw new LeitosIndisponiveisException("Nenhum leito disponível para a especialidade " + alaEspecialidade + " no momento.");
        }

        Leito leito = leitosDisponiveis.getFirst();
        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);

        Leito leitoOcupado = leitoService.ocuparLeito(leito, pacienteConsultado);

        Quarto quarto = leitoOcupado.getQuarto();
        List<Leito> leitosQuarto = leitoService.consultarTodosLeitosPorQuartoId(quarto.getId());

        boolean todosOcupados = leitosQuarto.stream().allMatch(l -> l.getStatus().equals(Status.OCUPADO));
        if (todosOcupados){
            quartoService.ocuparQuarto(quarto);
        }

        LogInternacao logSalvo = dataprovider.salvar(
                new LogInternacao(
                        null,
                        leitoOcupado,
                        pacienteConsultado,
                        LocalDateTime.now(),
                        null
                ));

        log.info("Salvo com sucesso: {}", logSalvo);
        return logSalvo;
    }

    public LogInternacao darAltaPaciente(Long idPaciente) {
        log.info("Inciando processo de dar alta para o paciente. Id do paciente: {}", idPaciente);

        LogInternacao logInternadoConsultado = consultarLogPorPacienteId(idPaciente);
        Leito leitoDesocupado = leitoService.desocuparLeito(logInternadoConsultado.getLeito());

        Quarto quarto = leitoDesocupado.getQuarto();
        quartoService.liberarQuarto(quarto);

        logInternadoConsultado.setLeito(leitoDesocupado);
        logInternadoConsultado.setDataAlta(LocalDateTime.now());

        LogInternacao logSalvo = dataprovider.salvar(logInternadoConsultado);

        log.info("Salvo com sucesso: {}", logSalvo);
        return logSalvo;
    }

    public LogInternacao consultarLogPorPacienteId(Long idPaciente) {
        log.info("Consultando log por paciente. Id do paciente: {}", idPaciente);

        Optional<LogInternacao> logOptional = dataprovider.consultarPorPacienteIdSemAlta(idPaciente);

        if (logOptional.isEmpty()) {
            throw new LogInternacaoNaoEncontradoException("Log de internacao não encontrado por paciente");
        }

        log.info("Log consultado com sucesso: {}", logOptional.get());
        return logOptional.get();
    }

    public void consultarPacienteInternado(Long idPaciente) {
        log.info("Consultando paciente internado. Id do paciente: {}", idPaciente);

        Optional<LogInternacao> pacienteInternado = dataprovider.consultarPorPacienteIdSemAlta(idPaciente);

        if (pacienteInternado.isPresent()) {
            throw new PacienteInternadoException("Paciente já está internado");
        }

        log.info("Paciente consultado com sucesso");
    }

    public List<LogInternacao> consultarTodosLogsPorPaciente(Long idPaciente) {
        log.info("Consultando todos os logs por paciente. Id do paciente: {}", idPaciente);

        List<LogInternacao> logInternacaoList = dataprovider.consultarTodosLogsPorPaciente(idPaciente);

        log.info("Logs por paciente consultados com sucesso: {}", logInternacaoList);
        return logInternacaoList;
    }

    public List<LogInternacao> consultarTodosLogsPorLeito(Long idLeito) {
        log.info("Consultando todos os logs por leito. Id do leito: {}", idLeito);

        List<LogInternacao> logInternacaoList = dataprovider.consultarTodosLogsPorLeito(idLeito);

        log.info("Logs por leito consultados com sucesso: {}", logInternacaoList);
        return logInternacaoList;
    }

    public List<LogInternacao> consultarTodosInternados() {
        log.info("Consultando todos os pacientes internados.");

        List<LogInternacao> logInternacaoList = dataprovider.consultarTodosInternados();

        log.info("Internados consultados com sucesso: {}", logInternacaoList);
        return logInternacaoList;
    }
}
