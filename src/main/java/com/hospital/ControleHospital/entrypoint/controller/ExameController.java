package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.ExameService;
import com.hospital.ControleHospital.entrypoint.dto.ExameDto;
import com.hospital.ControleHospital.mapper.ExameMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/exames")
@RequiredArgsConstructor
public class ExameController {

    private final ExameService service;

    @PostMapping
    public ResponseEntity<ExameDto> agendarExame(@RequestBody @Valid ExameDto novoExame) {

        ExameDto exameDto = ExameMapper.domainParaDto(
                service.agendarExame(ExameMapper.dtoParaDomain(novoExame))
        );

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/exames/{id}")
                        .buildAndExpand(exameDto.getId())
                        .toUri()
        ).body(exameDto);
    }
}
