package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.QuartoDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuartoService {

    @Autowired
    private QuartoDataProvider dataProvider;

    @Autowired
    private PacienteService pacienteService;

    @Autowired
    @Lazy
    private LeitoService leitoService;

    public void cadastrarQuarto(Integer qtdQuartos, Ala ala) {

        Quarto novoQuarto = new Quarto(
                null,
                null,
                Status.LIBERADO,
                ala
        );

        for (int i=0;i<qtdQuartos;i++){
            String codigo = ala.getEspecialidade().substring(0, 3).toUpperCase() + (i+1);
            novoQuarto.setCodigo(codigo);

            dataProvider.salvar(novoQuarto);
        }
    }

    public QuartoPacienteResponse consultarQuartoPorPaciente(Long idPaciente) {

        Paciente pacienteConsultado = pacienteService.consultarPorId(idPaciente);
        Leito leitoConsultado = leitoService.consultarPorPacienteId(idPaciente);

        return new QuartoPacienteResponse(
                leitoConsultado.getQuarto(),
                pacienteConsultado
        );

    }

    public List<Quarto> consultarTodosPorEspecialidade(String alaEspecialidade) {
        return dataProvider.consultarTodosPorEspecialidade(alaEspecialidade);
    }

    public void ocuparQuarto(Quarto quarto) {

        quarto.setStatus(Status.OCUPADO);
        dataProvider.salvar(quarto);
    }

    public void liberarQuarto(Quarto quarto) {

        quarto.setStatus(Status.LIBERADO);
        dataProvider.salvar(quarto);
    }

    public QuartoEspecialidadeResponse consultarQuantidadeQuartosPorEspecialidade(String especialidade) {

        List<Quarto> quartosTotal = consultarTodosPorEspecialidade(especialidade);
        List<Quarto> quartosLivres = quartosTotal.stream().filter(quarto -> quarto.getStatus().equals(Status.LIBERADO)).toList();
        List<Quarto> quartosOcupados = quartosTotal.stream().filter(quarto -> quarto.getStatus().equals(Status.OCUPADO)).toList();

        return new QuartoEspecialidadeResponse(
                especialidade,
                quartosLivres.size(),
                quartosOcupados.size(),
                quartosTotal.size()
        );
    }
}
