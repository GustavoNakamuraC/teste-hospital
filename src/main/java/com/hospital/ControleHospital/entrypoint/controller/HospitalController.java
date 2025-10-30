package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.HospitalService;
import com.hospital.ControleHospital.entrypoint.dto.HospitalDto;
import com.hospital.ControleHospital.mapper.HospitalMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hospitais")
public class HospitalController {

    private final HospitalService service;

    @PostMapping
    public ResponseEntity<HospitalDto> cadastrarHospital(@RequestBody @Valid HospitalDto novoHospitalDto) {

        HospitalDto hospitalDto = HospitalMapper.domainParaDto(
                service.cadastrarHospital(HospitalMapper.dtoParaDomain(novoHospitalDto))
        );

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/hospitais/{id}")
                        .buildAndExpand(hospitalDto.getId())
                        .toUri()
        ).body(hospitalDto);
    }
}
