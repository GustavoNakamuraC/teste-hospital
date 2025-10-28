package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.Leito;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity(name = "LogInternacao")
@Table(name = "logs_internacao")
public class LogInternacaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany
    @JoinColumn(name = "leito_id")
    private List<LeitoEntity> leito;

    @OneToMany
    @JoinColumn(name = "paciente_id")
    private List<PacienteEntity> paciente;

    private LocalDate dataInternamento;
    private LocalDate dataAlta;

    public LogInternacaoEntity() {
    }

    public LogInternacaoEntity(Long id, List<LeitoEntity> leito, List<PacienteEntity> paciente, LocalDate dataInternamento, LocalDate dataAlta) {
        this.id = id;
        this.leito = leito;
        this.paciente = paciente;
        this.dataInternamento = dataInternamento;
        this.dataAlta = dataAlta;
    }


    public Long getId() {
        return id;
    }

    public List<LeitoEntity> getLeito() {
        return leito;
    }

    public List<PacienteEntity> getPaciente() {
        return paciente;
    }

    public LocalDate getDataInternamento() {
        return dataInternamento;
    }

    public LocalDate getDataAlta() {
        return dataAlta;
    }
}
