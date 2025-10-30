package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.dataprovider.AlaDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlaService {

    private final AlaDataProvider dataProvider;
    private final HospitalService hospitalService;
    private final QuartoService quartoService;
    private final LeitoService leitoService;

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
