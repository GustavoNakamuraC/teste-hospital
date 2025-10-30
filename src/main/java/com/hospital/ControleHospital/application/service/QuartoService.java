package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.QuartoDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuartoService {

    private final QuartoDataProvider dataProvider;

    public void cadastrarQuarto(Integer qtdQuartos, Ala ala) {
        log.info("Cadastrando quarto. Quantidade: {}, Ala: {}", qtdQuartos, ala);

        Quarto novoQuarto = new Quarto(
                null,
                null,
                Status.LIBERADO,
                ala
        );

        for (int i=0;i<qtdQuartos;i++){
            String codigo = ala.getEspecialidade().substring(0, 3).toUpperCase() + (i+1);
            novoQuarto.setCodigo(codigo);

            Quarto quartoSalvo = dataProvider.salvar(novoQuarto);
            log.info("Cadastrado com sucesso! Quarto: {}", quartoSalvo);
        }


    }

    public List<Quarto> consultarTodosPorEspecialidade(String alaEspecialidade) {
        log.info("Consultando quartos por especialidade. Especialidade: {}", alaEspecialidade);

        List<Quarto> quartosConsultados = dataProvider.consultarTodosPorEspecialidade(alaEspecialidade);

        log.info("Quartos consultados com sucesso! Quartos: {}", quartosConsultados);
        return quartosConsultados;
    }

    public List<Quarto> consultarTodosQuartosLiberados() {
        log.info("Consultando quartos liberados.");

        List<Quarto> quartosConsultados = dataProvider.consultarTodosLiberados();

        log.info("Quartos consultados com sucesso! Quartos: {}", quartosConsultados);
        return quartosConsultados;
    }

    public void ocuparQuarto(Quarto quarto) {
        log.info("Ocupando quarto. Quarto: {}", quarto);

        quarto.setStatus(Status.OCUPADO);
        dataProvider.salvar(quarto);

        log.info("Quarto ocupado com sucesso!");
    }

    public void liberarQuarto(Quarto quarto) {
        log.info("Liberando quarto. Quarto: {}", quarto);

        quarto.setStatus(Status.LIBERADO);
        dataProvider.salvar(quarto);

        log.info("Quarto liberado com sucesso!");
    }
}
