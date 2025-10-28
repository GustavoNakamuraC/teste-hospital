package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LogInternacaoNaoEncontradoException;
import com.hospital.ControleHospital.application.exception.LeitosIndisponiveisException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LeitoDataProvider;

import com.hospital.ControleHospital.infrastructure.dataprovider.LogInternacaoDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LeitoService {

    @Autowired
    private LeitoDataProvider dataprovider;

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private LogInternacaoDataProvider logInternacaoDataProvider;

    public void cadastrarLeito(Integer qtdLeitos, String alaEspecialidade) {
        List<Quarto> quartoList = quartoService.consutarTodosPorEspecialidade(alaEspecialidade);

        Leito leito = new Leito(
                null,
                null,
                Status.LIBERADO,
                null,
                null
        );

        quartoList.forEach((quarto)-> {
            for (int i=0;i<qtdLeitos;i++){
                String codigo = quarto.getCodigo() + "-" + (i+1);
                leito.setCodigo(codigo);

                leito.setQuarto(quarto);
                dataprovider.salvar(leito);
            }
        });
    }

    public LogInternacao internarPaciente(String alaEspecialidade, Long idPaciente) {
        List<Leito> leitosDisponiveis = consultarLeitosDisponiveisPorEspecialidade(alaEspecialidade);

        if (leitosDisponiveis.isEmpty()){
            throw new LeitosIndisponiveisException("Nenhum leito disponível para a especialidade " + alaEspecialidade + " no momento.");
        }

        Leito leito = leitosDisponiveis.getFirst();

        Paciente paciente = pacienteService.consultarPorId(idPaciente);
        leito.setPaciente(paciente);
        leito.setStatus(Status.OCUPADO);

        Leito leitoSalvo = dataprovider.salvar(leito);

        LogInternacao logSalvo = logInternacaoDataProvider.salvar(
                new LogInternacao(
                    null,
                    leitoSalvo,
                    paciente,
                    LocalDate.now(),
                    null
        ));

        return logSalvo;
    }

    public LogInternacao darAltaPaciente(Long idPaciente) {
        LogInternacao logInternadoSalvo = consultarLogPorPacienteId(idPaciente);

        Leito leitoOcupado = logInternadoSalvo.getLeito();
        leitoOcupado.setStatus(Status.LIBERADO);
        leitoOcupado.setPaciente(null);

        Leito leitoDesocupado = dataprovider.salvar(leitoOcupado);

        logInternadoSalvo.setLeito(leitoDesocupado);
        logInternadoSalvo.setDataAlta(LocalDate.now());

        return logInternacaoDataProvider.salvar(logInternadoSalvo);
    }

    private LogInternacao consultarLogPorPacienteId(Long idPaciente) { // MANDAR PARA O LOGINTERNACAO SERVICE
        Optional<LogInternacao> logOptional = logInternacaoDataProvider.consultarPorPacienteId(idPaciente);

        if (logOptional.isEmpty()) {
            throw new LogInternacaoNaoEncontradoException("Log de internacao não encontrado por paciente");
        }

        return logOptional.get();
    }

    private List<Leito> consultarLeitosDisponiveisPorEspecialidade(String alaEspecialidade) {
        return dataprovider.consultarDisponiveisPorEspecialidade(alaEspecialidade);
    }

}
