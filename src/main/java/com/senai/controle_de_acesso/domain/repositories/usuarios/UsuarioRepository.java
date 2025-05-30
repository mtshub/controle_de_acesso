package com.senai.controle_de_acesso.domain.repositories.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findAllByStatusTrue();
    Optional<Usuario> findByIdAcesso(String idAcesso);
    Optional<Usuario> findBycpf(String username);
}

