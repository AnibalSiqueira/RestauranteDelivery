package com.tudiminas.model.entity;

import java.time.LocalDateTime;

public class PasswordResetToken {

    private Integer id_token;
    private Integer id_usuario;
    private String token;
    private LocalDateTime expiracao;
    private Boolean usado;

    public Integer getId_token() {
        return id_token;
    }

    public void setId_token(Integer id_token) {
        this.id_token = id_token;
    }

    public Integer getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(Integer id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getExpiracao() {
        return expiracao;
    }

    public void setExpiracao(LocalDateTime expiracao) {
        this.expiracao = expiracao;
    }

    public Boolean getUsado() {
        return usado;
    }

    public void setUsado(Boolean usado) {
        this.usado = usado;
    }

    public boolean isValido() {
        return token != null && !usado && expiracao != null && expiracao.isAfter(LocalDateTime.now());
    }
}
