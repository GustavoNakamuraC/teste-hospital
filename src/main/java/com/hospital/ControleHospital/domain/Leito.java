package com.hospital.ControleHospital.domain;

public class Leito {
    private Long id;
    private String codigo;
    private Status status;
    private Quarto quarto;
    private Paciente paciente;

    public Leito(Long id, String codigo, Status status, Quarto quarto, Paciente paciente) {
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

    public Quarto getQuarto() {
        return quarto;
    }

    public void setQuarto(Quarto quarto) {
        this.quarto = quarto;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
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
