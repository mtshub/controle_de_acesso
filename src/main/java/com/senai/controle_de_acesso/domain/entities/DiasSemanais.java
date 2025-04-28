package com.senai.controle_de_acesso.domain.entities;

public enum DiasSemanais {
    SEGUNDA_FEIRA(""),
    TERCA_FEIRA(""),
    QUARTA_FEIRA(""),
    QUINTA_FEIRA(""),
    SEXTA_FEIRA(""),
    SABADO(""),
    DOMINGO("");


    private final String descricao;

    DiasSemanais(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
