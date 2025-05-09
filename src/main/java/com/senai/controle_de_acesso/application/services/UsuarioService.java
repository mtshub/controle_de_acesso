package com.senai.controle_de_acesso.application.services;

import com.senai.controle_de_acesso.application.dto.UsuarioDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;
import com.senai.controle_de_acesso.domain.entities.usuarios.Profressor;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    public void cadastrarUsuario(UsuarioDTO dto) {
        Usuario usuario;

        switch (dto.tipoDeUsuario()) {
            case ALUNO -> usuario = new Aluno();
            case AQV -> usuario = new AQV();
            case COORDENADOR -> usuario = new Coordenador();
            case PROFRESSOR -> usuario = new Profressor();
            default -> throw new IllegalArgumentException("Tipo de suario invalido");
        }

        usuario.setNome(dto.nome());
        usuario.setCpf(dto.cpf());
        usuario.setEmail(dto.email());
        usuario.setDataNascimento(dto.dataNascimento());
        usuario.setIdAcesso("");
        usuario.setSenha("");
        usuario.setStatus(true);

        usuarioRepository.save(usuario);
    }

    public List<UsuarioDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(
                        usuario -> new UsuarioDTO(
                                usuario.getId(),
                                usuario.getNome(),
                                usuario.getCpf(),
                                usuario.getTelefone(),
                                usuario.getDataNascimento(),
                                usuario.getEmail(),
                                usuario.getTipoDeUsuario(),
                                usuario.isStatus()
                        )
                ).toList();
    }

    public Optional<UsuarioDTO> listarPorId(Long id) {
        return usuarioRepository.findById(id).map(
                usuario -> new UsuarioDTO(
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getCpf(),
                        usuario.getTelefone(),
                        usuario.getDataNascimento(),
                        usuario.getEmail(),
                        usuario.getTipoDeUsuario(),
                        usuario.isStatus()
                )
        );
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
