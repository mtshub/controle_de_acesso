package com.senai.controle_de_acesso.domain.repositories.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CoordenadorRepository extends JpaRepository<Coordenador, Long> {
    List<Coordenador> findByStatusTrue();
}
