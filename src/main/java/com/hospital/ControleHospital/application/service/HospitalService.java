package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.HospitalNaoEncontradoException;
import com.hospital.ControleHospital.domain.Hospital;
import com.hospital.ControleHospital.infrastructure.dataprovider.HospitalDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HospitalService {

    @Autowired
    private HospitalDataProvider dataProvider;

    public Hospital cadastrarHospital(Hospital novoHospital) {
        return dataProvider.salvar(novoHospital);
    }

    public Hospital consultarHospitalPorId(Long id) {
        Optional<Hospital> hospital = dataProvider.consultarPorId(id);

        if(hospital.isEmpty()){
            System.out.println();
            throw new HospitalNaoEncontradoException("Hospital não encontrado");
        }

        return hospital.get();
    }
}
