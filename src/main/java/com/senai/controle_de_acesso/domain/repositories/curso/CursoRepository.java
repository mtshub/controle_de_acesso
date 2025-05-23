package com.senai.controle_de_acesso.domain.repositories.curso;


import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
}

