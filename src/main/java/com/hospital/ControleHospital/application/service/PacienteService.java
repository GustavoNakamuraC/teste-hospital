package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.PacienteNaoEncontradoException;
import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.dataprovider.PacienteDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PacienteService {

    private static final Logger log = LoggerFactory.getLogger(PacienteService.class);

    @Autowired
    private PacienteDataProvider dataProvider;

    public Paciente cadastrarPaciente(Paciente novoPaciente) {
        log.info("Cadastrando paciente: {}",  novoPaciente);

        Paciente pacienteSalvo = dataProvider.salvar(novoPaciente);

        log.info("Paciente cadastrado com sucesso: {}",  pacienteSalvo);
        return pacienteSalvo;
    }

    public Paciente consultarPorId(Long idPaciente) {
        log.info("Consultando paciente por id: {}", idPaciente);

        Optional<Paciente> optionalPaciente = dataProvider.consultarPorId(idPaciente);

        if(optionalPaciente.isEmpty()) {
            throw new PacienteNaoEncontradoException("Paciente não encontrado no banco de dados.");
        }

        log.info("Paciente consultado com sucesso: {}", optionalPaciente.get());
        return optionalPaciente.get();
    }
}
