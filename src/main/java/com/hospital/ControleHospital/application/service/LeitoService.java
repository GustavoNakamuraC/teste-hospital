package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.domain.Quarto;
import com.hospital.ControleHospital.domain.Status;
import com.hospital.ControleHospital.infrastructure.dataprovider.LeitoDataProvider;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeitoService {

    @Autowired
    private LeitoDataProvider dataProvider;

    @Autowired
    private QuartoService quartoService;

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
                dataProvider.salvar(leito);
            }
        });
    }
}
