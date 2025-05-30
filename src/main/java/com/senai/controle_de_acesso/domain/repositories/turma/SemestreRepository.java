package com.senai.controle_de_acesso.domain.repositories.turma;

import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SemestreRepository extends JpaRepository<Semestre, Long> {
}
