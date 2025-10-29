package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.dataprovider.AlaDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlaService {

    private static final Logger log = LoggerFactory.getLogger(AlaService.class);

    @Autowired
    private AlaDataProvider dataProvider;

    @Autowired
    private HospitalService hospitalService;

    @Autowired
    private QuartoService quartoService;

    @Autowired
    private LeitoService leitoService;

    public Ala cadastrarAla(Ala novaAla, Integer qtdQuartos, Integer qtdLeitos) {
        log.info("Cadastrando Ala {}", novaAla);

        Hospital hospitalConsultado = hospitalService.consultarHospitalPorId(novaAla.getHospital().getId());
        novaAla.setHospital(hospitalConsultado);

        Ala alaSalva = dataProvider.salvar(novaAla);

        quartoService.cadastrarQuarto(qtdQuartos, alaSalva);
        leitoService.cadastrarLeito(qtdLeitos, alaSalva.getEspecialidade());

        log.info("Ala cadastrada com sucesso: {}",  alaSalva);
        return alaSalva;
    }
}
