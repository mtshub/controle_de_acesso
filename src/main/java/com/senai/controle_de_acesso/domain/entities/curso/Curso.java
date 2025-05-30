package com.senai.controle_de_acesso.domain.entities.curso;

import com.senai.controle_de_acesso.domain.enums.TipoDeCurso;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Enumerated(EnumType.STRING)
    private TipoDeCurso tipoDeCurso;

    private Integer cargaHorario;
    private Integer toleranciaMinutos;

    @OneToMany(mappedBy = "curso")
    private List<UnidadeCurriculares> unidadeCurriculares;

    public Curso(String titulo, TipoDeCurso tipoDeCurso, Integer cargaHorario, Integer toleranciaMinutos) {
        this.titulo = titulo;
        this.tipoDeCurso = tipoDeCurso;
        this.cargaHorario = cargaHorario;
        this.toleranciaMinutos = toleranciaMinutos;
    }
}




