package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.Status;
import jakarta.persistence.*;

@Entity(name = "Leito")
@Table(name = "leitos")
public class LeitoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "quarto_id")
    private QuartoEntity quarto;

    @OneToOne
    @JoinColumn(name = "paciente_id")
    private PacienteEntity paciente;

    public LeitoEntity() {
    }

    public LeitoEntity(Long id, String codigo, Status status, QuartoEntity quarto, PacienteEntity paciente) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.quarto = quarto;
        this.paciente = paciente;
    }


    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public Status getStatus() {
        return status;
    }

    public QuartoEntity getQuarto() {
        return quarto;
    }

    public PacienteEntity getPaciente() {
        return paciente;
    }

    @Override
    public String toString() {
        return "LeitoEntity{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status=" + status +
                ", quarto=" + quarto +
                ", paciente=" + paciente +
                '}';
    }
}
