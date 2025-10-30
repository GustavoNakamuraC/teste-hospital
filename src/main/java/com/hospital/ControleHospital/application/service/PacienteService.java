package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.PacienteNaoEncontradoException;
import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.infrastructure.dataprovider.PacienteDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PacienteService {

    private final PacienteDataProvider dataProvider;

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
