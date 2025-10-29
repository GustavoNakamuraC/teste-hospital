package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity(name = "LogInternacao")
@Table(name = "logs_internacao")
public class LogInternacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "leito_id")
    private LeitoEntity leito;

    @ManyToOne
    @JoinColumn(name = "paciente_id")
    private PacienteEntity paciente;

    private LocalDateTime dataInternamento;
    private LocalDateTime dataAlta;

    public LogInternacaoEntity() {
    }

    public LogInternacaoEntity(Long id, LeitoEntity leito, PacienteEntity paciente, LocalDateTime dataInternamento, LocalDateTime dataAlta) {
        this.id = id;
        this.leito = leito;
        this.paciente = paciente;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }


    public Long getId() {
        return id;
    }

    public LeitoEntity getLeito() {
        return leito;
    }

    public PacienteEntity getPaciente() {
        return paciente;
    }

    public LocalDateTime getDataInternamento() {
        return dataInternamento;
    }

    public LocalDateTime getDataAlta() {
        return dataAlta;
    }
}
