package com.hospital.ControleHospital.infrastructure.entity;

import com.hospital.ControleHospital.domain.Status;
import jakarta.persistence.*;

@Entity(name = "Quarto")
@Table(name = "quartos")
public class QuartoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String codigo;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne()
    @JoinColumn(name = "ala_id")
    private AlaEntity ala;

    public QuartoEntity() {
    }

    public QuartoEntity(Long id, String codigo, Status status, AlaEntity ala) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.ala = ala;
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

    public AlaEntity getAla() {
        return ala;
    }

    @Override
    public String toString() {
        return "QuartoEntity{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status=" + status +
                ", ala=" + ala +
                '}';
    }
}
