package com.hospital.ControleHospital.entrypoint.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class MedicoDto {

    private Long id;

    @NotBlank(message = "O nome do médico é obrigatório.")
    private String nome;

    @NotBlank(message = "O CRM do médico é obrigatório.")
//    @Pattern(
//            regexp = "^[A-Z]{2}\\d{4,6}$",
//            message = "O CRM deve conter as duas letras do estado seguidas de 4 a 6 números (exemplo: SP123456)."
//    )
    private String crm;

    @NotBlank(message = "A especialidade do médico é obrigatória.")
    private String especialidade;
}
