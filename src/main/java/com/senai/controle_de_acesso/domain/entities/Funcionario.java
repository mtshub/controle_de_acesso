package com.senai.controle_de_acesso.domain.entities;

import jakarta.persistence.Entity;


@Entity
public class Funcionario extends Usuario{
    private String cargo;

    public Funcionario() {
    }

    public Funcionario(Long id, Integer idAcesso, String nome, String telefone, String email, String foto, String cargo) {
        super(id, idAcesso, nome, telefone, email, foto);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}
