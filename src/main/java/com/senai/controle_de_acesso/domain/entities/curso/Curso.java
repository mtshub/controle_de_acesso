package com.senai.controle_de_acesso.domain.entities.curso;

import com.senai.controle_de_acesso.domain.enums.TipoDeCurso;
import jakarta.persistence.*;
import lombok.Data;


import java.util.List;
@Entity
@Data
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Enumerated(EnumType.STRING)
    private TipoDeCurso tipoDeCurso;

    private Integer cargaHorario;
    private Integer toleranciaMinutos;
    private Integer qtdSemestres;


    @OneToMany(mappedBy = "curso")
    private List<UnidadeCurriculares> unidadeCurriculares;

    }




