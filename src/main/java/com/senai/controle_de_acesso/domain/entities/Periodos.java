package com.senai.controle_de_acesso.domain.entities;

public enum Periodos {
    MANHA(""),
    TARDE(""),
    NOITE("");



    private final String descricao;

    Periodos(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
