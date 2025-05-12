package com.senai.controle_de_acesso.domain.entities.turma;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.enums.Periodos;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Periodos periodos;
    private String dataInicial;
    private String horarioDeEntrada;
    private Integer quantidadeDeSemestres;
    private Integer quantidadeDeAulasPorDia;
    private boolean ativo;



    @ManyToOne
    private Curso curso;

    @OneToMany
    private List<SubTurma> subTurmas;

}
