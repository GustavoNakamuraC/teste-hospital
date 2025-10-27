package com.hospital.ControleHospital.application.exception;

public class HospitalNaoEncontradoException extends RuntimeException {
    public HospitalNaoEncontradoException(String message) {
        super(message);
    }
}
