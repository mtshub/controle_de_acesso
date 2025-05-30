package com.senai.controle_de_acesso.domain.repositories.turma;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubTurmaRepository extends JpaRepository<SubTurma, Long> {
}
