package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.MedicoJaCadastradoException;
import com.hospital.ControleHospital.domain.Medico;
import com.hospital.ControleHospital.infrastructure.dataprovider.MedicoDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class MedicoService {

    private final MedicoDataProvider dataProvider;

    public Medico cadastrarMedico(Medico novoMedico) {
        log.info("Cadastrando Medico: {}", novoMedico);

        Optional<Medico> medicoCrm = dataProvider.consultarPorCrm(novoMedico.getCrm());

        if (medicoCrm.isPresent()) {
            throw new MedicoJaCadastradoException("CRM do medico já cadastrado no banco.");
        }

        Medico medicoSalvo = dataProvider.salvar(novoMedico);

        log.info("Medico salvo com sucesso: {}", medicoSalvo);
        return medicoSalvo;
    }
}
