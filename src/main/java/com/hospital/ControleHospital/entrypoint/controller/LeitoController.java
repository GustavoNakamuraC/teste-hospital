package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.LeitoService;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoDto;
import com.hospital.ControleHospital.entrypoint.dto.LogInternacaoRequestDto;
import com.hospital.ControleHospital.mapper.LogInternacaoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/leitos")
public class LeitoController {

    @Autowired
    private LeitoService leitoService;

    @PatchMapping("/internar")
    public ResponseEntity<LogInternacaoDto> internarPaciente(@RequestBody LogInternacaoRequestDto logInternacaoRequestDto) {
        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                leitoService.internarPaciente(logInternacaoRequestDto.getAlaEspecialidade(), logInternacaoRequestDto.getIdPaciente())
        );

        return ResponseEntity.ok(logInternacaoDto);
    }

    @PatchMapping("/alta/paciente/{idPaciente}")
    public ResponseEntity<LogInternacaoDto> darAltaPaciente(@PathVariable("idPaciente") Long idPaciente) {
        LogInternacaoDto logInternacaoDto = LogInternacaoMapper.domainParaDto(
                leitoService.darAltaPaciente(idPaciente)
        );

        return ResponseEntity.ok(logInternacaoDto);
    }
}
