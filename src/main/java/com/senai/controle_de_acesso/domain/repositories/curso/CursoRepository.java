package com.senai.controle_de_acesso.domain.repositories.curso;


import com.senai.controle_de_acesso.application.dto.curso.CursoDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}

