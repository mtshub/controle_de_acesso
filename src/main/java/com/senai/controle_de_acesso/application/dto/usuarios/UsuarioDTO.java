package com.senai.controle_de_acesso.application.dto.usuarios;

import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;

public record UsuarioDTO(
        Long id,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario
)
{}
