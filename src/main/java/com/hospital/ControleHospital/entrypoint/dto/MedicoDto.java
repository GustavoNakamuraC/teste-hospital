package com.hospital.ControleHospital.entrypoint.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class MedicoDto {

    private Long id;
    private String nome;
    private String crm;
    private String especialidade;
}
