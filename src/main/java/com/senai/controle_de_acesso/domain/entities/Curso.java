package com.senai.controle_de_acesso.domain.entities;

import com.senai.controle_de_acesso.domain.object_value.TipoDeCurso;

import java.util.List;

public class Curso {


    private Long id;

    private String nome;

    private TipoDeCurso tipoDeCurso;

    private List<UnidadeCurriculares> unidadeCurriculares;

    private int tolerancia; //tolerancia é para ser os minutos de atraso Curso Tecnico e CAI tem a mesma tolerancia

}
