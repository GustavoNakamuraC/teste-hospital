package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.PacienteService;
import com.hospital.ControleHospital.entrypoint.dto.PacienteDto;
import com.hospital.ControleHospital.mapper.PacienteMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RequiredArgsConstructor
@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteService service;

    @PostMapping
    public ResponseEntity<PacienteDto> cadastrar(@RequestBody @Valid PacienteDto novoPacienteDto) {

        PacienteDto pacienteDto = PacienteMapper.domainParaDto(
                service.cadastrarPaciente(PacienteMapper.dtoParaDomain(novoPacienteDto))
        );

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/pacientes/{id}")
                        .buildAndExpand(pacienteDto.getId())
                        .toUri()
        ).body(pacienteDto);
    }
}
