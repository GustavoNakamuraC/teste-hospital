package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;

@Entity(name = "Hospital")
@Table(name = "hospitais")
public class HospitalEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    public HospitalEntity() {
    }

    public HospitalEntity(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "HospitalEntity{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
