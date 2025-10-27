package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.Ala;
import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.dataprovider.AlaDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlaService {

    @Autowired
    private AlaDataProvider dataProvider;

    @Autowired
    private HospitalService hospitalService;

    public Ala cadastrarAla(Ala novaAla, Integer qtdQuartos, Integer qtdLeitos) {

        Hospital hospital = hospitalService.consultarHospitalPorId(novaAla.getHospital().getId());
        novaAla.setHospital(hospital);

        // Cadastrar quartos

        // Cadastrar leitos (ver se não é dentro de quartos)

        return dataProvider.salvar(novaAla);
    }
}
