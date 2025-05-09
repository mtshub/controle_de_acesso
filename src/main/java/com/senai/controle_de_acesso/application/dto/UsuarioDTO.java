package com.senai.controle_de_acesso.application.dto;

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
        Boolean Status
)
{}
