package com.hospital.ControleHospital.domain;

public class Ala {

    private Long id;
    private String especialidade;
    private Hospital hospital;

    public Ala(Long id, String especialidade, Hospital hospital) {
        this.id = id;
        this.especialidade = especialidade;
        this.hospital = hospital;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long  id) {
        this.id = id;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital hospital) {
        this.hospital = hospital;
    }

    @Override
    public String toString() {
        return "Ala{" +
                "id=" + id +
                ", especialidade='" + especialidade + '\'' +
                ", hospital=" + hospital +
                '}';
    }
}
