package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.LogInternacaoService;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoRequestDto;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/internacoes")
public class LogInternacaoController {

    private final LogInternacaoService service;

    @PostMapping("/internar")
    public ResponseEntity<LogInternacaoDto> internarPaciente(@RequestBody @Valid LogInternacaoRequestDto logInternacaoRequestDto) {

        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                service.internarPaciente(
                        logInternacaoRequestDto.getAlaEspecialidade(),
                        logInternacaoRequestDto.getIdPaciente(),
                        logInternacaoRequestDto.getIdMedico())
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

    @PatchMapping("/vincular/medico/{idMedico}/paciente/{idPaciente}")
    public ResponseEntity<LogInternacaoDto> vincularMedico(
            @PathVariable("idMedico") Long idMedico,
            @PathVariable("idPaciente") Long idPaciente) {

        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                service.vincularMedico(idMedico, idPaciente)
        );

        return ResponseEntity.ok(logInternacaoDto);
    }
}
