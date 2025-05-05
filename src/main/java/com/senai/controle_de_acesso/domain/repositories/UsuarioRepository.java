package com.senai.controle_de_acesso.domain.repositories;

import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}

