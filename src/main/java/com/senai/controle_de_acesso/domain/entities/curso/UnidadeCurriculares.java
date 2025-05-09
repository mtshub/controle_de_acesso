package com.senai.controle_de_acesso.domain.entities.curso;

import com.senai.controle_de_acesso.domain.entities.usuarios.Profressor;
import jakarta.persistence.*;

import java.util.List;
import java.util.Map;

@Entity
public class UnidadeCurriculares {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer cargaHorariaTotal;

    @ElementCollection
    private Map<Integer,Integer> cargaHorariaPorSemestre; // semestre -> hora

    @ManyToOne
    private Curso curso;

    @ManyToMany
    private List<Profressor> profressors;
}
