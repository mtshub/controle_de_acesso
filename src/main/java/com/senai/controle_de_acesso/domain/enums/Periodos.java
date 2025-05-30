package com.senai.controle_de_acesso.domain.enums;

public enum Periodos {
    MANHA("M"),
    TARDE("T"),
    NOITE("N"),
    INTEGRAL("I");



    private final String sigla;

    Periodos(String sigla) {
        this.sigla = sigla;
    }

    public String getSigla() {
        return sigla;
    }
}
