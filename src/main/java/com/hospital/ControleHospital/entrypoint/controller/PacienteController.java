package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.PacienteService;
import com.hospital.ControleHospital.entrypoint.dto.PacienteDto;
import com.hospital.ControleHospital.mapper.PacienteMapper;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService service;

    @PostMapping
    public ResponseEntity<PacienteDto> cadastrar(@RequestBody PacienteDto novoPacienteDto) {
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
