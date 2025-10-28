package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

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

    private LocalDate dataInternamento;
    private LocalDate dataAlta;

    public LogInternacaoEntity() {
    }

    public LogInternacaoEntity(Long id, LeitoEntity leito, PacienteEntity paciente, LocalDate dataInternamento, LocalDate dataAlta) {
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

    public LocalDate getDataInternamento() {
        return dataInternamento;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }
}
