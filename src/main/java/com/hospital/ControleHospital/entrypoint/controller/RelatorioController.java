package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.RelatorioService;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.HistoricoPacienteResponseDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.PacienteLocalInternadoResponseDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoEspecialidadeResponseDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.QuartoPacienteResponseDto;
import com.hospital.ControleHospital.mapper.HistoricoPacienteResponseMapper;
import com.hospital.ControleHospital.mapper.relatorio.PacienteLocalInternadoResponseMapper;
import com.hospital.ControleHospital.mapper.relatorio.QuartoEspecialidadeResponseMapper;
import com.hospital.ControleHospital.mapper.relatorio.QuartoPacienteResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/historico/paciente/{idPaciente}")
    public ResponseEntity<Page<HistoricoPacienteResponseDto>> consultarHistoricoPaciente(
            @PathVariable Long idPaciente,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "dataInternamento") String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort).ascending());

        Page<HistoricoPacienteResponseDto> historicoPage = service.consultarHistoricoPaciente(idPaciente, pageable)
                .map(HistoricoPacienteResponseMapper::domainParaDto);

        return ResponseEntity.ok(historicoPage);
    }
}
