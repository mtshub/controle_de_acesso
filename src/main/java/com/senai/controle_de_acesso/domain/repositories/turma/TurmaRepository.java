package com.senai.controle_de_acesso.domain.repositories.turma;

import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
}
