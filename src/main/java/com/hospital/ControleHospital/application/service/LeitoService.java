package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.LeitoNaoEncontradoException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.LeitoDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeitoService {

    private static final Logger log = LoggerFactory.getLogger(LeitoService.class);

    @Autowired
    private LeitoDataProvider dataprovider;

    @Autowired
    private QuartoService quartoService;

    public void cadastrarLeito(Integer qtdLeitos, String alaEspecialidade) {
        log.info("Cadastrando Leito. Quantidade: {}, Especialidade: {}", qtdLeitos,alaEspecialidade);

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

                Leito leitoSalvo = dataprovider.salvar(novoLeito);
                log.info("Leito cadastrado com sucesso! Leito: {}", leitoSalvo);
            }
        });
    }

    public Leito consultarLeitoPorPacienteId(Long idPaciente) {
        log.info("Consultando leito por paciente. Id do paciente: {}", idPaciente);

        Optional<Leito> leitoOptional = dataprovider.consultarPorPacienteId(idPaciente);

        if (leitoOptional.isEmpty()) {
            throw new LeitoNaoEncontradoException("Leito nao encontrado por id do paciente.");
        }

        log.info("Leito encontrado com sucesso! Leito: {}", leitoOptional.get());
        return leitoOptional.get();
    }

    public List<Leito> consultarTodosLeitos() {
        log.info("Consultando todos leitos.");

        List<Leito> todosLeitos = dataprovider.consultarTodos();

        log.info("Leitos consultados com sucesso! Leitos: {}", todosLeitos);
        return todosLeitos;
    }

    public List<Leito> consultarLeitosLivresPorEspecialidade(String alaEspecialidade) {
        log.info("Consultando leitos por especialidade. Especialidade: {}", alaEspecialidade);

        List<Leito> leitosEspecialidade = dataprovider.consultarTodosLivresPorEspecialidade(alaEspecialidade);

        log.info("Leitos consultados com sucesso! Leitos: {}", leitosEspecialidade);
        return leitosEspecialidade;
    }

    public List<Leito> consultarTodosLeitosPorQuartoId(Long idQuarto) {
        log.info("Consultando leitos por quarto. Id do quarto: {}", idQuarto);

        List<Leito> leitoList = dataprovider.consultarTodosPorQuartoId(idQuarto);

        log.info("Leitos consultados: {}", leitoList);
        return leitoList;
    }

    public Leito ocuparLeito(Leito leitoDesocupado, Paciente pacienteConsultado) {
        log.info("Ocupando leito. Leito: {}", leitoDesocupado);

        leitoDesocupado.setStatus(Status.OCUPADO);
        leitoDesocupado.setPaciente(pacienteConsultado);

        Leito leitoAtualizado = dataprovider.salvar(leitoDesocupado);

        log.info("Leito atualizado: {}", leitoAtualizado);
        return leitoAtualizado;
    }

    public Leito desocuparLeito(Leito leitoOcupado) {
        log.info("Desocupando leito. Leito: {}", leitoOcupado);

        leitoOcupado.setStatus(Status.LIBERADO);
        leitoOcupado.setPaciente(null);

        Leito leitoAtualizado = dataprovider.salvar(leitoOcupado);

        log.info("Leito atualizado: {}", leitoAtualizado);
        return leitoAtualizado;
    }
}
