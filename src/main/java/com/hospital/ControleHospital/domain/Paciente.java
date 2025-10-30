package com.hospital.ControleHospital.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Paciente {

    private Long id;
    private String nome;
    private Medico medico;
}
