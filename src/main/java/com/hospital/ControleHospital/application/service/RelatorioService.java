package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.domain.relatorio.PacienteLocalInternadoResponse;
import com.hospital.ControleHospital.domain.relatorio.QuartoEspecialidadeResponse;
import com.hospital.ControleHospital.domain.relatorio.QuartoPacienteResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelatorioService {

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private LeitoService leitoService;

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private LogInternacaoService logInternacaoService;

    public QuartoPacienteResponse consultarQuartoPorPaciente(Long idPaciente) {

        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);
        Leito leitoConsultado = leitoService.consultarPorPacienteId(idPaciente);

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
}
