package com.hospital.ControleHospital.entrypoint.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class PacienteDto {

    private Long id;

    @NotBlank(message = "O nome do paciente é obrigatório.")
    private String nome;
}
