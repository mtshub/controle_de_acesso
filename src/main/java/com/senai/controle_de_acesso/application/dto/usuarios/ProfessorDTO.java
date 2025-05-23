package com.senai.controle_de_acesso.application.dto.usuarios;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;
import java.util.ArrayList;


public record ProfessorDTO(
        Long id,
        String idAcesso,
        String nome,
        String cpf,
        LocalDate dataNascimento,
        String email
) {
    public static ProfessorDTO toDTO(Professor prof) {
        return new ProfessorDTO(
                prof.getId(),
                prof.getIdAcesso(),
                prof.getNome(),
                prof.getCpf(),
                prof.getDataNascimento(),
                prof.getEmail()
        );
    }

    public Professor fromDTO() {
        return new Professor(
                id,
                idAcesso,
                nome,
                cpf,
                dataNascimento,
                null,
                email,
                "",
                null,
                true,
                new ArrayList<>()
        );
    }

}
