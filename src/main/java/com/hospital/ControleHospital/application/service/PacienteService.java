package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.dataprovider.PacienteDataProvider;
import com.hospital.ControleHospital.infrastructure.entity.PacienteEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    @Autowired
    private PacienteDataProvider dataProvider;

    public Paciente cadastrarPaciente(Paciente novoPaciente){
        return dataProvider.salvar(novoPaciente);
    }
}
