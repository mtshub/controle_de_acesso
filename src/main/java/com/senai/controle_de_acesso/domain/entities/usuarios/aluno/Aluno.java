package com.senai.controle_de_acesso.domain.entities.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue("alunos")
@Data
public class Aluno extends Usuario {
    @OneToMany(mappedBy = "aluno")
    private List<Ocorrencia> ocorrencias;

    @OneToMany(mappedBy = "aluno")
    private List<Justificativa> justificativas;

    @ManyToMany
    private List<SubTurma> subTurmas;
}