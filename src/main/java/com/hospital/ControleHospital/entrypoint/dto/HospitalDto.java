package com.hospital.ControleHospital.entrypoint.dto;

public class HospitalDto {

    private Long id;
    private String nome;

    public HospitalDto(Long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "HospitalDto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                '}';
    }
}
