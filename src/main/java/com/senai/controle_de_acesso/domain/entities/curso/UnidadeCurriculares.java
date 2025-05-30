package com.senai.controle_de_acesso.domain.entities.curso;

import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;
import java.util.Map;

@Entity
@Data
@NoArgsConstructor
public class UnidadeCurriculares {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer cargaHorariaTotal;

    /* NÃO EXISTE NO DO PROFRESSOR
    @ElementCollection
    private Map<Integer,Integer> cargaHorariaPorSemestre; // semestre -> hora
    */

    @ManyToOne
    private Curso curso;

    @ManyToMany
    private List<Professor> professores;

 public UnidadeCurriculares(String nome, Integer cargaHorariaTotal) {
  this.nome = nome;
  this.cargaHorariaTotal = cargaHorariaTotal;
 }
}
