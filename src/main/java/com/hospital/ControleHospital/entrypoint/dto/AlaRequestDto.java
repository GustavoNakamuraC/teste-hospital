package com.hospital.ControleHospital.entrypoint.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class AlaRequestDto {

    private String especialidade;
    private HospitalDto hospital;
    private Integer qtdQuartos;
    private Integer qtdLeitos;
}
