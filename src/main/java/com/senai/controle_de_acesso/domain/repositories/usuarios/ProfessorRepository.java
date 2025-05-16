package com.senai.controle_de_acesso.domain.repositories.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    List<Professor> findAllByStatusTrue();
}
