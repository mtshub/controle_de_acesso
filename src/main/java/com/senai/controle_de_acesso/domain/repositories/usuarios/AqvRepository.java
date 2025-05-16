package com.senai.controle_de_acesso.domain.repositories.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface AqvRepository extends JpaRepository<AQV, Long> {
    List<AQV> findAllByStatusTrue();
}
