package com.senai.controle_de_acesso.application.services;

import com.senai.controle_de_acesso.application.dto.UsuarioDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;
import com.senai.controle_de_acesso.domain.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public void cadastrarUsuario(UsuarioDTO dto) {
        usuarioRepository.save(dto.fromDTO());
    }

    public List<UsuarioDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<UsuarioDTO> listarPorId(Long id) {
        return usuarioRepository.findById(id).map(UsuarioDTO::toDTO);
    }

    public boolean atualizarUsuario(Long id, UsuarioDTO usuarioDTO) {
        return usuarioRepository.findById(id).map(
                usuario -> {
                    usuario.atualizarUsuario(usuarioDTO);
                    usuarioRepository.save(usuario);
                    return true;
                }
        ).orElse(false);
    }

    public boolean deletarUsuario(Long id) {
        return usuarioRepository.findById(id).map(
                usuario -> {
                    usuario.setStatus(false);
                    usuarioRepository.save(usuario);
                    return true;
                }
        ).orElse(false);
    }
}
