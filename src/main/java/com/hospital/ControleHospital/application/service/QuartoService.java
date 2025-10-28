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

    public Quarto consultarQuartoPorPaciente(Long idPaciente) {

        pacienteService.consultarPorId(idPaciente);
        Leito leitoConsultado = leitoService.consultarPorPacienteId(idPaciente);

        return leitoConsultado.getQuarto();
    }

    public List<Quarto> consutarTodosPorEspecialidade(String alaEspecialidade) {
        return dataProvider.consultarTodosPorEspecialidade(alaEspecialidade);
    }

}
