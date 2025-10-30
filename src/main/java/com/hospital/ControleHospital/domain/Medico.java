package com.hospital.ControleHospital.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class Medico {

    private Long id;
    private String nome;
    private String crm;
    private String especialidade;
}
