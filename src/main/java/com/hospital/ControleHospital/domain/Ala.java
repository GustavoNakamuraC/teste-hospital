package com.hospital.ControleHospital.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Ala {

    private Long id;
    private String especialidade;
    private Hospital hospital;
}
