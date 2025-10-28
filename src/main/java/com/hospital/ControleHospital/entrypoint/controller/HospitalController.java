package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.HospitalService;
import com.hospital.ControleHospital.entrypoint.dto.HospitalDto;
import com.hospital.ControleHospital.entrypoint.dto.ResponseDto;
import com.hospital.ControleHospital.mapper.HospitalMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/hospitais")
public class HospitalController {

    @Autowired
    private HospitalService hospitalService;

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<HospitalDto> cadastrar(@RequestBody HospitalDto novoHospitalDto) {

        HospitalDto hospitalDto = HospitalMapper.domainParaDto(
                hospitalService.cadastrarHospital(HospitalMapper.dtoParaDomain(novoHospitalDto))
        );

        System.out.println(hospitalDto);
//        ResponseDto<HospitalDto> responseDto = new ResponseDto<>(hospitalDto);

        return ResponseEntity.created(
                UriComponentsBuilder
                        .newInstance()
                        .path("/hospitais/{id}")
                        .buildAndExpand(hospitalDto.getId())
                        .toUri()
        ).body(hospitalDto);
    }
}
