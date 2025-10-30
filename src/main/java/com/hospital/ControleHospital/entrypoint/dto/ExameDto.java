package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.StatusExame;
import com.hospital.ControleHospital.domain.TipoExame;
import jakarta.validation.constraints.Future;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class ExameDto {

    private Long id;

    @Future(message = "A data e hora do exame devem ser no futuro.")
    private LocalDateTime dataHora;
    private String nomeExame;
    private TipoExame tipoExame;
    private PacienteDto paciente;
    private MedicoDto medicoSolicitante;
    private StatusExame status;
}
