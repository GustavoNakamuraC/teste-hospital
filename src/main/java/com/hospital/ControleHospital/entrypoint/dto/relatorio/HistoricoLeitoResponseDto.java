package com.hospital.ControleHospital.entrypoint.dto.relatorio;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
@ToString
public class HistoricoLeitoResponseDto {

    private String codigoLeito;
    private String nomePaciente;
    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;
}
