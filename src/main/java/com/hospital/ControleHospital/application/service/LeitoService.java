package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LeitoNaoEncontradoException;
import com.hospital.ControleHospital.application.exception.LeitosIndisponiveisException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LeitoDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
    private LogInternacaoService logInternacaoService;

    public List<Leito> consultarTodosLeitos() {
        return dataprovider.consultarTodos();
    }

    public void cadastrarLeito(Integer qtdLeitos, String alaEspecialidade) {

        List<Quarto> quartoList = quartoService.consultarTodosPorEspecialidade(alaEspecialidade);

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

        logInternacaoService.consultarPacienteInternado(idPaciente);
        List<Leito> leitosDisponiveis = consultarLeitosLivresPorEspecialidade(alaEspecialidade);

        if (leitosDisponiveis.isEmpty()){
            throw new LeitosIndisponiveisException("Nenhum leito disponível para a especialidade " + alaEspecialidade + " no momento.");
        }

        Leito leito = leitosDisponiveis.getFirst();

        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);
        leito.setPaciente(pacienteConsultado);
        leito.setStatus(Status.OCUPADO);

        Leito leitoSalvo = dataprovider.salvar(leito);

        Quarto quarto = leitoSalvo.getQuarto();
        List<Leito> leitosQuarto = dataprovider.consultarLeitosPorQuarto(quarto.getId());

        boolean todosOcupados = leitosQuarto.stream().allMatch(l -> l.getStatus().equals(Status.OCUPADO));
        if (todosOcupados){
            quartoService.ocuparQuarto(quarto);
        }

        return logInternacaoService.cadastrarLog(
                new LogInternacao(
                    null,
                    leitoSalvo,
                    pacienteConsultado,
                    LocalDateTime.now(),
                    null
        ));
    }

    public LogInternacao darAltaPaciente(Long idPaciente) {

        LogInternacao logInternadoSalvo = logInternacaoService.consultarLogPorPacienteId(idPaciente);

        Leito leitoOcupado = logInternadoSalvo.getLeito();
        leitoOcupado.setStatus(Status.LIBERADO);
        leitoOcupado.setPaciente(null);

        Leito leitoDesocupado = dataprovider.salvar(leitoOcupado);

        Quarto quarto = leitoDesocupado.getQuarto();
        quartoService.liberarQuarto(quarto);

        logInternadoSalvo.setLeito(leitoDesocupado);
        logInternadoSalvo.setDataAlta(LocalDateTime.now());

        return logInternacaoService.cadastrarLog(logInternadoSalvo);
    }

    public List<Leito> consultarLeitosLivresPorEspecialidade(String alaEspecialidade) {
        return dataprovider.consultarLivresPorEspecialidade(alaEspecialidade);
    }

    public List<LogInternacao> consultarHistoricoLeito(Long idLeito) {
        return logInternacaoService.consultarTodosLogsPorLeito(idLeito);
    }

    public Leito consultarPorPacienteId(Long idPaciente) {
        Optional<Leito> leitoOptional = dataprovider.consultarPorPacienteId(idPaciente);

        if (leitoOptional.isEmpty()) {
            throw new LeitoNaoEncontradoException("Leito por id do paciente nao encontrado.");
        }

        return leitoOptional.get();
    }
}
