package com.senai.controle_de_acesso.application.services.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.UsuarioDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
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

    public List<UsuarioDTO> listarUsuariosAtivos() {
        return usuarioRepository.findAllByStatusTrue().stream()
                .map(UsuarioDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<UsuarioDTO> listarPorIdAtivo(Long id) {
        return usuarioRepository.findById(id).filter(Usuario::isStatus).map(UsuarioDTO::toDTO);
    }

    public boolean atualizarUsuario(Long id, UsuarioDTO usuarioDTO) {
        return usuarioRepository.findById(id).map(
                usuario -> {
                    atualizarInformacoes(usuario, usuarioDTO);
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

    private void atualizarInformacoes(Usuario usuario, UsuarioDTO dto) {
        if(dto.nome() != null && !dto.nome().isBlank()) {
            usuario.setNome(dto.nome());
        }

        if(dto.cpf() != null && !dto.cpf().isBlank()) {
            usuario.setCpf(dto.cpf());
        }

        if(dto.dataNascimento() != null) {
            usuario.setDataNascimento(dto.dataNascimento());
        }

        if(dto.email() != null && !dto.email().isBlank()) {
            usuario.setEmail(dto.email());
        }

        if(dto.telefone() != null && !dto.telefone().isBlank()) {
            usuario.setTelefone(dto.telefone());
        }
    }
}
