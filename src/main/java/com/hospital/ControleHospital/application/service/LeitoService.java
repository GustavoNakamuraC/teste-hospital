package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LeitosIndisponiveisException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LeitoDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LeitoService {

    @Autowired
    private LeitoDataProvider dataprovider;

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    private LogInternacaoService logInternacaoService;

    public void cadastrarLeito(Integer qtdLeitos, String alaEspecialidade) {

        List<Quarto> quartoList = quartoService.consutarTodosPorEspecialidade(alaEspecialidade);

        Leito novoLeito = new Leito(
                null,
                null,
                Status.LIBERADO,
                null,
                null
        );

        quartoList.forEach(quarto -> {
            for (int i=0;i<qtdLeitos;i++){
                String codigo = quarto.getCodigo() + "-" + (i+1);

                novoLeito.setCodigo(codigo);
                novoLeito.setQuarto(quarto);

                dataprovider.salvar(novoLeito);
            }
        });
    }

    public LogInternacao internarPaciente(String alaEspecialidade, Long idPaciente) {

        List<Leito> leitosDisponiveis = consultarLeitosDisponiveisPorEspecialidade(alaEspecialidade);

        if (leitosDisponiveis.isEmpty()){
            throw new LeitosIndisponiveisException("Nenhum leito disponível para a especialidade " + alaEspecialidade + " no momento.");
        }

        Leito leito = leitosDisponiveis.getFirst();

        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);
        leito.setPaciente(pacienteConsultado);
        leito.setStatus(Status.OCUPADO);

        Leito leitoSalvo = dataprovider.salvar(leito);

        return logInternacaoService.cadastrarLog(
                new LogInternacao(
                    null,
                    leitoSalvo,
                    pacienteConsultado,
                    LocalDate.now(),
                    null
        ));
    }

    public LogInternacao darAltaPaciente(Long idPaciente) {

        LogInternacao logInternadoSalvo = logInternacaoService.consultarLogPorPacienteId(idPaciente);

        Leito leitoOcupado = logInternadoSalvo.getLeito();
        leitoOcupado.setStatus(Status.LIBERADO);
        leitoOcupado.setPaciente(null);

        Leito leitoDesocupado = dataprovider.salvar(leitoOcupado);

        logInternadoSalvo.setLeito(leitoDesocupado);
        logInternadoSalvo.setDataAlta(LocalDate.now());

        return logInternacaoService.cadastrarLog(logInternadoSalvo);
    }

    private List<Leito> consultarLeitosDisponiveisPorEspecialidade(String alaEspecialidade) {
        return dataprovider.consultarDisponiveisPorEspecialidade(alaEspecialidade);
    }

}
