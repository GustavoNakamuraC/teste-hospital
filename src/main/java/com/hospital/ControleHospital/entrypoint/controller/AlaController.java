package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.AlaService;
import com.hospital.ControleHospital.entrypoint.dto.AlaDto;
import com.hospital.ControleHospital.entrypoint.dto.AlaRequestDto;
import com.hospital.ControleHospital.mapper.AlaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/alas")
public class AlaController {

    @Autowired
    private AlaService service;

    @PostMapping
    public ResponseEntity<AlaDto> cadastrarAla(@RequestBody AlaRequestDto alaRequest) {

        AlaDto dtoRequest = new AlaDto(null, alaRequest.getEspecialidade(), alaRequest.getHospital());

        AlaDto alaDto = AlaMapper.domainParaDto(
                service.cadastrarAla(AlaMapper.dtoParaDomain(dtoRequest), alaRequest.getQtdQuartos(), alaRequest.getQtdLeitos())
        );

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/alas/{id}")
                        .buildAndExpand(alaDto.getId())
                        .toUri()
        ).body(alaDto);
    }
}
