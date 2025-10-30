package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.StatusExame;
import com.hospital.ControleHospital.domain.TipoExame;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class ExameDto {

    private Long id;

    @NotNull(message = "A data e hora do exame são obrigatórias.")
    @Future(message = "A data e hora do exame devem ser no futuro.")
    private LocalDateTime dataHora;

    @NotBlank(message = "O nome do exame é obrigatório.")
    private String nomeExame;

    @NotNull(message = "O tipo do exame é obrigatório.")
    private TipoExame tipoExame;

    @NotNull(message = "O paciente do exame é obrigatório.")
    private PacienteDto paciente;

    @NotNull(message = "O médico solicitante é obrigatório.")
    private MedicoDto medicoSolicitante;

    private StatusExame status;
}
