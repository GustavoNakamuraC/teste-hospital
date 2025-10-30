package com.hospital.ControleHospital.entrypoint.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class AlaRequestDto {

    @NotBlank(message = "A especialidade da ala é obrigatória.")
    private String especialidade;

    @NotNull(message = "O hospital é obrigatório.")
    private HospitalDto hospital;

    @NotNull(message = "A quantidade de quartos é obrigatória.")
    @PositiveOrZero(message = "A quantidade de quartos não pode ser negativa.")
    private Integer qtdQuartos;

    @NotNull(message = "A quantidade de leitos é obrigatória.")
    @PositiveOrZero(message = "A quantidade de leitos não pode ser negativa.")
    private Integer qtdLeitos;
}
