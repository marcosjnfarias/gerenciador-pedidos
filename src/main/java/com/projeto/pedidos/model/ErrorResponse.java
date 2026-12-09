package com.projeto.pedidos.model;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {

    private LocalDateTime timestamp;
    private String mensagem;
    private int status;
    private Map<String, String> erros;

    public ErrorResponse(LocalDateTime timestamp, String mensagem, int status) {
        this.timestamp = timestamp;
        this.mensagem = mensagem;
        this.status = status;
    }

    public ErrorResponse(LocalDateTime timestamp, String mensagem, int status, Map<String, String> erros) {
        this.timestamp = timestamp;
        this.mensagem = mensagem;
        this.status = status;
        this.erros = erros;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Map<String, String> getErros() {
        return erros;
    }

    public void setErros(Map<String, String> erros) {
        this.erros = erros;
    }
}
