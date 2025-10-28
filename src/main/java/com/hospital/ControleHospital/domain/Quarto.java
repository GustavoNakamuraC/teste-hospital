package com.hospital.ControleHospital.domain;

public class Quarto {

    private Long id;
    private String codigo;
    private Status status;
    private Ala ala;

    public Quarto(Long id, String codigo, Status status, Ala ala) {
        this.id = id;
        this.codigo = codigo;
        this.status = status;
        this.ala = ala;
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

    public Ala getAla() {
        return ala;
    }

    public void setAla(Ala ala) {
        this.ala = ala;
    }

    @Override
    public String toString() {
        return "Quarto{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", status='" + status + '\'' +
                ", ala=" + ala +
                '}';
    }
}
