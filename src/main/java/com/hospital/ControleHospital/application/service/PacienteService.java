package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.PacienteNaoEncontradoException;
import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.dataprovider.PacienteDataProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteDataProvider dataProvider;

    public Paciente cadastrarPaciente(Paciente novoPaciente) {
        return dataProvider.salvar(novoPaciente);
    }

    public Paciente consultarPorId(Long id) {

        Optional<Paciente> optionalPaciente = dataProvider.consultarPorId(id);

        if(optionalPaciente.isEmpty()) {
            throw new PacienteNaoEncontradoException("Paciente não encontrado no banco de dados.");
        }

        return optionalPaciente.get();
    }
}
