package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.RelatorioService;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.*;
import com.hospital.ControleHospital.mapper.relatorio.*;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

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

    @GetMapping("/historico/leito/{idLeito}")
    public ResponseEntity<List<HistoricoLeitoResponseDto>> consultarHistoricoLeito(@PathVariable Long idLeito) {

        List<HistoricoLeitoResponseDto> historicoLeito = new ArrayList<>();
        List<LogInternacaoDto> logList = service.consultarHistoricoLeito(idLeito).stream()
                .map(LogInternacaoMapper::domainParaDto).toList();

        for (LogInternacaoDto log : logList) {
            historicoLeito.add(new HistoricoLeitoResponseDto(
                    log.getLeito().getCodigo(),
                    log.getPaciente().getNome(),
                    log.getDataInternamento(),
                    log.getDataAlta()
            ));
        }

        return ResponseEntity.ok(historicoLeito);
    }

    @GetMapping("/pacientes-internados")
    public ResponseEntity<List<PacienteInternadoResponseDto>> consultarPacientesInternados() {

        List<PacienteInternadoResponseDto> pacienteInternados = service.consultarPacientesInternados().stream()
                .map(PacienteInternadoResponseMapper::domainParaDto).toList();

        return ResponseEntity.ok(pacienteInternados);
    }
}
