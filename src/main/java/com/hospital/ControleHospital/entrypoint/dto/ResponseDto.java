package com.hospital.ControleHospital.entrypoint.dto;

import java.util.List;

public class ResponseDto<T> {
    private T dado;
    private ErroDto erro;

    // Construtores
    public ResponseDto() {
    }

    public ResponseDto(T dado) {
        this.dado = dado;
    }

    // Métodos
    public static <T> ResponseDto<T> comErro(ErroDto erro) {
        ResponseDto<T> responseDto = new ResponseDto<>();
        responseDto.setErro(erro);
        return responseDto;
    }

    public void setErro(ErroDto erro) {
        this.erro = erro;
    }

    // Classe Erro
    public static class ErroDto {
        private List<String> erros;

        public List<String> getErros() {
            return erros;
        }
        public void setErros(List<String> erros) {
            this.erros = erros;
        }
    }
}
