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

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public QuartoEntity getQuarto() {
        return quarto;
    }

    public void setQuarto(QuartoEntity quarto) {
        this.quarto = quarto;
    }

    public PacienteEntity getPaciente() {
        return paciente;
    }

    public void setPaciente(PacienteEntity paciente) {
        this.paciente = paciente;
    }

    @Override
    public String toString() {
        return "Leito{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status='" + status + '\'' +
                ", quarto=" + quarto +
                ", paciente=" + paciente +
                '}';
    }
}
