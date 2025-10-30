package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LeitosIndisponiveisException;
import com.hospital.ControleHospital.application.exception.LogInternacaoNaoEncontradoException;
import com.hospital.ControleHospital.application.exception.PacienteInternadoException;
import com.hospital.ControleHospital.application.exception.VinculoJaCadastradoException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LogInternacaoDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogInternacaoService {

    private final LogInternacaoDataProvider dataprovider;
    private final LeitoService leitoService;
    private final PacienteService pacienteService;
    private final QuartoService quartoService;
    private final MedicoService medicoService;

    public LogInternacao internarPaciente(String alaEspecialidade, Long idPaciente, Long idMedico) {
        log.info("Iniciando internacao paciente. Especialidade: {}, Id do paciente: {}, Id do medico: {}", alaEspecialidade, idPaciente, idMedico);

        consultarPacienteInternado(idPaciente);
        List<Leito> leitosDisponiveis = leitoService.consultarLeitosLivresPorEspecialidade(alaEspecialidade);

        if (leitosDisponiveis.isEmpty()){
            throw new LeitosIndisponiveisException("Nenhum leito disponível para a especialidade " + alaEspecialidade + " no momento.");
        }

        Leito leito = leitosDisponiveis.getFirst();

        Medico medicoConsultado;

        if (idMedico != null) {
            medicoConsultado = medicoService.consultarMedicoPorId(idMedico);
        } else {
            medicoConsultado = null;
        }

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
                        null,
                        medicoConsultado
                ));

        log.info("Paciente internado com sucesso: {}", logSalvo);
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

        log.info("Paciente teve alta com sucesso: {}", logSalvo);
        return logSalvo;
    }

    public LogInternacao vincularMedico(Long idMedico, Long idPaciente) {
        log.info("Vinculando médico à um paciente. Id do médico: {}, Id do paciente: {}", idMedico, idPaciente);

        LogInternacao logInternacao = consultarLogPorPacienteId(idPaciente);
        Medico medico = medicoService.consultarMedicoPorId(idMedico);

        if (logInternacao.getMedico() != null) {
            throw new VinculoJaCadastradoException("Paciente já tem um vinculo com médico.");
        }

        logInternacao.setMedico(medico);
        LogInternacao logSalvo = dataprovider.salvar(logInternacao);

        log.info("Médico vinculado a paciente com sucesso: {}", logSalvo);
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
