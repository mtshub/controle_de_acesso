package com.senai.controle_de_acesso.domain.repositories.turma.horario;

import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioPadrao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HorarioPadraoRepository extends JpaRepository<HorarioPadrao, Long> {
}
