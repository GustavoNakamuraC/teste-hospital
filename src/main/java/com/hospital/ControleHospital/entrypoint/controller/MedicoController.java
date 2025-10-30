package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.MedicoService;
import com.hospital.ControleHospital.entrypoint.dto.MedicoDto;
import com.hospital.ControleHospital.mapper.MedicoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
public class MedicoController {

    private final MedicoService service;

    @PostMapping
    public ResponseEntity<MedicoDto> cadastrarMedico(@RequestBody @Valid MedicoDto medicoDto) {

        MedicoDto medicoDtoSalvo = MedicoMapper.domainParaDto(
                service.cadastrarMedico(MedicoMapper.dtoParaDomain(medicoDto))
        );

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/medicos/{id}")
                        .buildAndExpand(medicoDtoSalvo.getId())
                        .toUri()
        ).body(medicoDtoSalvo);
    }

}
