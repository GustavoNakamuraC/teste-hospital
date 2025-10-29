package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.LeitoService;
import com.hospital.ControleHospital.entrypoint.dto.LeitoDto;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoRequestDto;
import com.hospital.ControleHospital.entrypoint.dto.relatorio.HistoricoLeitoResponseDto;
import com.hospital.ControleHospital.mapper.LeitoMapper;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/leitos")
public class LeitoController {

    @Autowired
    private LeitoService service;

    @GetMapping
    public ResponseEntity<List<LeitoDto>> consultarTodosLeitos() {

        List<LeitoDto> todosLeitos = service.consultarTodosLeitos().stream()
                .map(LeitoMapper::domainParaDto).toList();

        return ResponseEntity.ok(todosLeitos);
    }

    @GetMapping("/{especialidade}/livre")
    public ResponseEntity<List<LeitoDto>> consultarLeitosLivresPorEspecialidade(@PathVariable String especialidade) {

        List<LeitoDto> leitosLivres = service.consultarLeitosLivresPorEspecialidade(especialidade).stream()
                .map(LeitoMapper::domainParaDto).toList();

        return ResponseEntity.ok(leitosLivres);
    }

    @GetMapping("/historico/{idLeito}")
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

    @PatchMapping("/internar")
    public ResponseEntity<LogInternacaoDto> internarPaciente(@RequestBody LogInternacaoRequestDto logInternacaoRequestDto) {

        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                service.internarPaciente(logInternacaoRequestDto.getAlaEspecialidade(), logInternacaoRequestDto.getIdPaciente())
        );

        return ResponseEntity.ok(logInternacaoDto);
    }

    @PatchMapping("/alta/paciente/{idPaciente}")
    public ResponseEntity<LogInternacaoDto> darAltaPaciente(@PathVariable("idPaciente") Long idPaciente) {

        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                service.darAltaPaciente(idPaciente)
        );

        return ResponseEntity.ok(logInternacaoDto);
    }
}
