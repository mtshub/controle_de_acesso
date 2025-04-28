package com.senai.controle_de_acesso.domain.entities;

import java.util.List;

public class Turma {

    private String nome;
    private List<SubTurma> subTurmas;
    private Periodos periodos;
    private Curso curso;
    private String dataInicial;
    private String HorarioDeEntrada;
    private int QuantidadeDeSemestres;

}
