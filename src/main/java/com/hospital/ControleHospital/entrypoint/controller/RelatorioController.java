package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.RelatorioService;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.PacienteLocalInternadoResponseDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoEspecialidadeResponseDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoPacienteResponseDto;
import com.hospital.ControleHospital.mapper.relatorio.PacienteLocalInternadoResponseMapper;
import com.hospital.ControleHospital.mapper.relatorio.QuartoEspecialidadeResponseMapper;
import com.hospital.ControleHospital.mapper.relatorio.QuartoPacienteResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private RelatorioService service;

    @GetMapping("/quarto/paciente/{idPaciente}")
    public ResponseEntity<QuartoPacienteResponseDto> consultarQuartoPaciente(@PathVariable Long idPaciente) {

        QuartoPacienteResponseDto quartoPaciente = QuartoPacienteResponseMapper.domainParaDto(
                service.consultarQuartoPorPaciente(idPaciente)
        );

        return ResponseEntity.ok(quartoPaciente);
    }

    @GetMapping("/quartos/especialidade/{especialidade}")
    public ResponseEntity<QuartoEspecialidadeResponseDto> consultarQuantidadeQuartosPorEspecialidade(@PathVariable String especialidade) {

        QuartoEspecialidadeResponseDto quartoEspecialidade = QuartoEspecialidadeResponseMapper.domainParaDto(
                service.consultarQuantidadeQuartosPorEspecialidade(especialidade)
        );

        return ResponseEntity.ok(quartoEspecialidade);
    }

    @GetMapping("/local/paciente/{idPaciente}")
    public ResponseEntity<PacienteLocalInternadoResponseDto> consultarLocalPacienteInternado(@PathVariable Long idPaciente) {

        PacienteLocalInternadoResponseDto localPaciente = PacienteLocalInternadoResponseMapper.domainParaDto(
                service.consultarLocalPacienteInternado(idPaciente)
        );

        return ResponseEntity.ok(localPaciente);
    }
}
