package com.senai.controle_de_acesso.domain.entities.turma;

import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioPadrao;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioSemanal;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioBase;
import jakarta.persistence.*;

import java.util.List;

@Entity

public class SubTurma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne
    private Turma turma;


    @ManyToMany(mappedBy = "subTurmas")
    private List<Aluno> alunos;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "horario_padrao_id")
    private HorarioPadrao horarioPadrao;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "sub_turma_id")
    private  List<HorarioSemanal> horarioSemanais;
}
