package com.hospital.ControleHospital.application.exception;

public class PacienteNaoEncontradoException extends RuntimeException {
    public PacienteNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
