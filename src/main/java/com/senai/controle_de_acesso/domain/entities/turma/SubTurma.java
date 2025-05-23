package com.senai.controle_de_acesso.domain.entities.turma;

import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioPadrao;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioSemanal;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioBase;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class SubTurma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;


    @ManyToMany(mappedBy = "subTurmas")
    private List<Aluno> alunos;

   @OneToMany(mappedBy = "subTurma", cascade = CascadeType.ALL, orphanRemoval = true )
    private List<Semestre> semestres;
}
