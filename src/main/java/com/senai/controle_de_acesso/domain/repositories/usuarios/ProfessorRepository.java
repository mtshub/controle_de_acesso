package com.senai.controle_de_acesso.domain.repositories.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
    List<Professor> findAllByStatusTrue();
    Optional<Professor> findFirstByOrderByIdAsc();
}
