package com.senai.controle_de_acesso.domain.entities.turma;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.enums.Periodos;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String siglaDaTurma;
    private Periodos periodos;
    private LocalDate dataInicial;
    private LocalTime horarioDeEntrada;
    private Integer quantidadeDeSemestres;
    private Integer quantidadeDeAulasPorDia;

    @ManyToOne
    private Curso curso;

    @OneToMany(mappedBy = "turma", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SubTurma> subTurmas;

}
