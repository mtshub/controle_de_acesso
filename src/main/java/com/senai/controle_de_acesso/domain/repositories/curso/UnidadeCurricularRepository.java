package com.senai.controle_de_acesso.domain.repositories.curso;

import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UnidadeCurricularRepository extends JpaRepository<UnidadeCurriculares, Long> {
    void deleteAllByCursoId(Long cursoId);
}
