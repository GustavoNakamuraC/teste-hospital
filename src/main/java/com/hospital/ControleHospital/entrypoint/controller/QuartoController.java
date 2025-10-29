package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.QuartoService;
import com.hospital.ControleHospital.entrypoint.dto.QuartoDto;
import com.hospital.ControleHospital.entrypoint.dto.QuartoResponseDto;
import com.hospital.ControleHospital.mapper.QuartoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    @Autowired
    private QuartoService service;

    @GetMapping("/liberados")
    public ResponseEntity<List<QuartoResponseDto>> consultarTodosQuartosLiberados() {

        List<QuartoDto> quartosLiberados = service.consultarTodosQuartosLiberados().stream()
                .map(QuartoMapper::domainParaDto).toList();

        List<QuartoResponseDto> responseDtoList = new ArrayList<>();

        for (QuartoDto quartoDto : quartosLiberados) {
            responseDtoList.add(new QuartoResponseDto(
                    quartoDto.getAla().getEspecialidade(),
                    quartoDto.getCodigo()
            ));
        }

        return ResponseEntity.ok(responseDtoList);
    }
}
