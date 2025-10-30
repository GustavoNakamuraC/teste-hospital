package com.hospital.ControleHospital.entrypoint.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@ToString
public class LogInternacaoRequestDto {

    @NotNull(message = "O ID do paciente é obrigatório.")
    private Long idPaciente;

    @NotBlank(message = "A especialidade da ala é obrigatória.")
    private String alaEspecialidade;

    private Long idMedico;
}
