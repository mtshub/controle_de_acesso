package com.senai.controle_de_acesso.domain.entities;


import jakarta.persistence.Entity;

@Entity
public class RegistroDeAcesso {
    private Usuario usuario;
    private String horario;
    private String data;

    public RegistroDeAcesso() {
    }

    public RegistroDeAcesso(Usuario usuario, String horario, String data) {
        this.usuario = usuario;
        this.horario = horario;
        this.data = data;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getHorario() {
        return horario;
    }

    public String getData() {
        return data;
    }

    @Override
    public String toString() {
        return "RegistroDeAcesso{" +
                "usuario=" + usuario +
                ", horario='" + horario + '\'' +
                ", data='" + data + '\'' +
                '}';
    }
}
