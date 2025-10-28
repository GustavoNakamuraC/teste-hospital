package com.hospital.ControleHospital.infrastructure.entity;

import jakarta.persistence.*;

@Entity(name = "Ala")
@Table(name = "alas")
public class AlaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String especialidade;

    @ManyToOne
    @JoinColumn(name = "hospital_id")
    private HospitalEntity hospital;

    public AlaEntity() {
    }

    public AlaEntity(Long id, String especialidade, HospitalEntity hospital) {
        this.id = id;
        this.especialidade = especialidade;
        this.hospital = hospital;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public HospitalEntity getHospital() {
        return hospital;
    }

    public void setHospital(HospitalEntity hospital) {
        this.hospital = hospital;
    }

    @Override
    public String toString() {
        return "AlaEntity{" +
                "id=" + id +
                ", especialidade='" + especialidade + '\'' +
                ", hospital=" + hospital +
                '}';
    }
}
