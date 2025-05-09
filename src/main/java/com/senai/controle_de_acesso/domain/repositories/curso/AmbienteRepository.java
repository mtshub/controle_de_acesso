package com.senai.controle_de_acesso.domain.repositories.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AmbienteRepository extends JpaRepository<Ambiente, Long> {
}
