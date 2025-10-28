package com.hospital.ControleHospital.entrypoint.dto;

import com.hospital.ControleHospital.domain.Leito;
import com.hospital.ControleHospital.domain.Paciente;

import java.time.LocalDate;
import java.util.List;

public class LogInternacaoDto {

    private Long id;
    private List<LeitoDto> leitoDto;
    private List<PacienteDto> pacienteDto;
    private LocalDate dataInternamento;
    private LocalDate dataAlta;

    public LogInternacaoDto(Long id, List<LeitoDto> leitoDto, List<PacienteDto> pacienteDto, LocalDate dataInternamento, LocalDate dataAlta) {
        this.id = id;
        this.leitoDto = leitoDto;
        this.pacienteDto = pacienteDto;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }

    public Long getId() {
        return id;
    }

    public List<LeitoDto> getLeitoDto() {
        return leitoDto;
    }

    public List<PacienteDto> getPacienteDto() {
        return pacienteDto;
    }

    public LocalDate getDataInternamento() {
        return dataInternamento;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }

    @Override
    public String toString() {
        return "LogInternacaoDto{" +
                "id=" + id +
                ", leitoDto=" + leitoDto +
                ", pacienteDto=" + pacienteDto +
                ", dataInternamento=" + dataInternamento +
                ", dataAlta=" + dataAlta +
                '}';
    }
}
