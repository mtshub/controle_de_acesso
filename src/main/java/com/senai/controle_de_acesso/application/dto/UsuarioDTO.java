package com.senai.controle_de_acesso.application.dto;

import com.senai.controle_de_acesso.domain.enus.TipoDeUsuario;

import java.time.LocalDate;

public record UsuarioDTO(
        Long id,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario

) {
}
