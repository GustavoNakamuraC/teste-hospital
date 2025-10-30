package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.domain.relatorio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final PacienteService pacienteService;
    private final LeitoService leitoService;
    private final QuartoService quartoService;
    private final LogInternacaoService logInternacaoService;

    public QuartoPacienteResponse consultarQuartoPorPaciente(Long idPaciente) {

        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);
        Leito leitoConsultado = leitoService.consultarLeitoPorPacienteId(idPaciente);

        return new QuartoPacienteResponse(
                leitoConsultado.getQuarto(),
                pacienteConsultado
        );

    }

    public QuartoEspecialidadeResponse consultarQuantidadeQuartosPorEspecialidade(String especialidade) {

        List<Quarto> quartosTotal = quartoService.consultarTodosPorEspecialidade(especialidade);
        List<Quarto> quartosLivres = quartosTotal.stream().filter(quarto -> quarto.getStatus().equals(Status.LIBERADO)).toList();
        List<Quarto> quartosOcupados = quartosTotal.stream().filter(quarto -> quarto.getStatus().equals(Status.OCUPADO)).toList();

        return new QuartoEspecialidadeResponse(
                especialidade,
                quartosLivres.size(),
                quartosOcupados.size(),
                quartosTotal.size()
        );
    }

    public PacienteLocalInternadoResponse consultarLocalPacienteInternado(Long idPaciente) {

        LogInternacao logPaciente = logInternacaoService.consultarLogPorPacienteId(idPaciente);

        return new PacienteLocalInternadoResponse(
                logPaciente.getLeito().getQuarto().getAla().getHospital().getNome(),
                logPaciente.getLeito().getQuarto().getAla().getEspecialidade(),
                logPaciente.getLeito().getQuarto().getCodigo(),
                logPaciente.getPaciente().getNome(),
                logPaciente.getDataInternamento()
        );
    }

    public Page<HistoricoPacienteResponse> consultarHistoricoPaciente(Long idPaciente, Pageable pageable) {

        List<HistoricoPacienteResponse> historicoPacienteList = new ArrayList<>();
        List<LogInternacao> logsPaciente = logInternacaoService.consultarTodosLogsPorPaciente(idPaciente);

        for (LogInternacao logInternacao : logsPaciente) {
            historicoPacienteList.add(new HistoricoPacienteResponse(
                    logInternacao.getPaciente().getNome(),
                    logInternacao.getLeito().getQuarto().getAla().getEspecialidade(),
                    logInternacao.getDataInternamento(),
                    logInternacao.getDataAlta()
            ));
        }

        return new PageImpl<>(historicoPacienteList, pageable, historicoPacienteList.size());

    }

    public List<LogInternacao> consultarHistoricoLeito(Long idLeito) {
        return logInternacaoService.consultarTodosLogsPorLeito(idLeito);
    }

    public List<PacienteInternadoResponse> consultarPacientesInternados() {

        List<PacienteInternadoResponse> pacienteInternados = new ArrayList<>();
        List<LogInternacao> logsInternados = logInternacaoService.consultarTodosInternados();

        for (LogInternacao logInternacao : logsInternados) {
            int qtdDiasInternamento = (int) ChronoUnit.DAYS.between(logInternacao.getDataInternamento(), LocalDateTime.now());

            pacienteInternados.add(new PacienteInternadoResponse(
                    logInternacao.getPaciente().getNome(),
                    logInternacao.getLeito().getQuarto().getAla().getEspecialidade(),
                    logInternacao.getDataInternamento(),
                    qtdDiasInternamento
            ));

        }

        pacienteInternados.sort(Comparator.comparing(PacienteInternadoResponse::getDataInternamento));

        return pacienteInternados;
    }
}
