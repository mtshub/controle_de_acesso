package com.senai.controle_de_acesso.domain.object_value;

public enum TipoDeCurso {
     CURSO_TECNICO("" ),//tem 45 min
    CURSO_DE_APRENDIZAGEM_INDUSTRIAL("");//tem 50 min

    private final String descricao;

    TipoDeCurso(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
