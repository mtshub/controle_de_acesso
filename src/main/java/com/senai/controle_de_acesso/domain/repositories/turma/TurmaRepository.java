package com.senai.controle_de_acesso.domain.repositories.turma;

import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
    List<Turma> findByAtivoTrue();
}
