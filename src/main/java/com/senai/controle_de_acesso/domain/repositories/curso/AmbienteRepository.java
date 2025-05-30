package com.senai.controle_de_acesso.domain.repositories.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AmbienteRepository extends JpaRepository<Ambiente, Long> {
    List<Ambiente> findByAtivoTrue();
}
