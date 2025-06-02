package com.senai.controle_de_acesso.domain.repositories.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    List<Aluno> findByStatusTrue();
    Optional<Aluno> findByIdAcesso(String idAcesso);
}

