package com.hospital.ControleHospital.application.service;

import com.hospital.ControleHospital.application.exception.HorarioInvalidoException;
import com.hospital.ControleHospital.application.exception.MedicoSolicitanteInvalidoException;
import com.hospital.ControleHospital.domain.*;
import com.hospital.ControleHospital.infrastructure.dataprovider.ExameDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ExameService {

    private final ExameDataProvider dataProvider;
    private final LogInternacaoService logInternacaoService;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    public Exame agendarExame(Exame novoExame) {
        log.info("Cadastrando exame:  {}", novoExame);

        Paciente pacienteConsultado = pacienteService.consultarPorId(novoExame.getPaciente().getId());
        Medico medicoConsultado = medicoService.consultarMedicoPorId(novoExame.getMedicoSolicitante().getId());


        LogInternacao logInternacao = logInternacaoService.consultarLogPorPacienteId(novoExame.getPaciente().getId());
        if (!logInternacao.getMedico().getId().equals(medicoConsultado.getId())) {
            throw new MedicoSolicitanteInvalidoException("Médico solicitante é invalido para este paciente.");
        }


        Optional<Exame> exameOptional = dataProvider.consultarPorPacienteIdAndDataHora(novoExame.getPaciente().getId(), novoExame.getDataHora());
        if (exameOptional.isPresent()) {
            throw new HorarioInvalidoException("Horario já reservado para exame.");
        }


        novoExame.setPaciente(pacienteConsultado);
        novoExame.setMedicoSolicitante(medicoConsultado);
        novoExame.setStatus(StatusExame.AGENDADO);
        Exame exameSalvo = dataProvider.salvar(novoExame);

        log.info("Exame salvo:  {}", exameSalvo);
        return exameSalvo;
    }

//    private boolean exameNoMesmoHorario(LocalDateTime dataHora) {
//
//    }
}
