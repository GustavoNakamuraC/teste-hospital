package com.hospital.ControleHospital.entrypoint.controller;

import com.hospital.ControleHospital.application.service.QuartoService;
import com.hospital.ControleHospital.entrypoint.dto.QuartoDto;
import com.hospital.ControleHospital.mapper.QuartoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    @Autowired
    private QuartoService service;

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<QuartoDto> consultarQuartoPaciente(@PathVariable Long idPaciente) {

        QuartoDto quartoPaciente = QuartoMapper.domainParaDto(
                service.consultarQuartoPorPaciente(idPaciente)
        );

        return ResponseEntity.ok(quartoPaciente);
    }
}
