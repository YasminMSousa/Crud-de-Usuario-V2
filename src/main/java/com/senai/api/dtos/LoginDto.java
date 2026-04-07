package com.senai.api.dtos;

public class LoginDto {
    private String login;
    private String senha;

    public LoginDto() {}

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}