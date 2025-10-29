package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.HospitalNaoEncontradoException;
import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.dataprovider.HospitalDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HospitalService {

    private static final Logger log = LoggerFactory.getLogger(HospitalService.class);

    @Autowired
    private HospitalDataProvider dataProvider;

    public Hospital cadastrarHospital(Hospital novoHospital) {
        log.info("Cadastrando Hospital: {}", novoHospital);

        Hospital hospitalSalvo = dataProvider.salvar(novoHospital);

        log.info("Hospital cadastrado com sucesso: {}", hospitalSalvo);
        return hospitalSalvo;
    }

    public Hospital consultarHospitalPorId(Long idHospital) {
        log.info("Consultando hospital por id: {}", idHospital);

        Optional<Hospital> hospitalConsultado = dataProvider.consultarPorId(idHospital);

        if(hospitalConsultado.isEmpty()){
            throw new HospitalNaoEncontradoException("Hospital não encontrado");
        }

        log.info("Hospital consultado com sucesso: {}", hospitalConsultado.get());
        return hospitalConsultado.get();
    }
}
