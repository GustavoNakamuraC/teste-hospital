package com.hospital.ControleHospital.domain.relatorio;

import com.hospital.ControleHospital.domain.Paciente;
import com.hospital.ControleHospital.domain.Quarto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class QuartoPacienteResponse {

    private Quarto quarto;
    private Paciente paciente;
}
