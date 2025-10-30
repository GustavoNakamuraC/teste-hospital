package com.hospital.ControleHospital.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Leito {

    private Long id;
    private String codigo;
    private Status status;
    private Quarto quarto;
    private Paciente paciente;

}
