package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.AlaService;
import com.hospital.ControleHospital.entrypoint.dto.AlaDto;
import com.hospital.ControleHospital.entrypoint.dto.ResponseDto;
import com.hospital.ControleHospital.mapper.AlaMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/alas")
public class AlaController {

    @Autowired
    private AlaService alaService;

    @PostMapping
    public ResponseEntity<ResponseDto<AlaDto>> cadastrar(@RequestBody AlaDto novaAlaDto, @RequestParam Integer qtdQuartos, @RequestParam Integer qtdLeitos) {

        AlaDto alaDto = AlaMapper.domainParaDto(
                alaService.cadastrarAla(AlaMapper.dtoParaDomain(novaAlaDto), qtdQuartos, qtdLeitos)
        );
        ResponseDto<AlaDto> responseDto = new ResponseDto<>(alaDto);

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/alas/{id}")
                        .buildAndExpand(alaDto.getId())
                        .toUri()
        ).body(responseDto);
    }
}
