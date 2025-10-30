package com.hospital.ControleHospital.entrypoint.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class AlaDto {

    private Long id;
    private String especialidade;
    private HospitalDto hospital;

}
