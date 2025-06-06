package com.senai.controle_de_acesso.domain.repositories.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OcorrenciaRepository extends JpaRepository<Ocorrencia, Long> {
    List<Ocorrencia> findByAlunoId(Long alunoId);
}
