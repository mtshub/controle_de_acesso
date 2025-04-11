package com.senai.controle_de_acesso.domain.entities;


public enum TipoAcesso {
    ENTRADA("Entrada"),
    SAIDA("Saída");

    private final String descricao;

    TipoAcesso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
