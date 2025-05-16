package com.senai.controle_de_acesso.application.dto.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;

public record UsuarioDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario,
        String Status
) {
    public static UsuarioDTO toDTO(Usuario usuario) {
        TipoDeUsuario tipoUsuario = switch (usuario) {
            case Aluno aluno -> TipoDeUsuario.ALUNO;
            case AQV aqv -> TipoDeUsuario.AQV;
            case Coordenador coord -> TipoDeUsuario.COORDENADOR;
            case Professor prof -> TipoDeUsuario.PROFESSOR;
            default -> throw new IllegalArgumentException("Tipo de suario invalido");
        };
        return new UsuarioDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getCpf(),
                usuario.getTelefone(),
                usuario.getDataNascimento(),
                usuario.getEmail(),
                tipoUsuario,
                usuario.getTipoStatus()
        );
    }

    public Usuario fromDTO() {
        Usuario usuario = switch (tipoDeUsuario) {
            case ALUNO -> new Aluno();
            case PROFESSOR -> new Professor();
            case COORDENADOR -> new Coordenador();
            case AQV -> new AQV();
        };

        usuario.setId(id);
        usuario.setNome(nome);
        usuario.setCpf(cpf);
        usuario.setEmail(email);
        usuario.setDataNascimento(dataNascimento);
        usuario.setTelefone(telefone);
        usuario.setStatus(true);
        usuario.setIdAcesso("");
        usuario.setSenha("");
        return usuario;
    }
}
