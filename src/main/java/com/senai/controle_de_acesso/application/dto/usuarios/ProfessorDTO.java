package com.senai.controle_de_acesso.application.dto.usuarios;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;

public record ProfessorDTO(
        Long id,
        String idAcesso,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario,
        String Status
) {
    public static ProfessorDTO toDTO(Professor prof) {
        return new ProfessorDTO(
                prof.getId(),
                prof.getIdAcesso(),
                prof.getNome(),
                prof.getCpf(),
                prof.getTelefone(),
                prof.getDataNascimento(),
                prof.getEmail(),
                TipoDeUsuario.PROFESSOR,
                prof.getTipoStatus()
        );
    }

    public Professor fromDTO() {
        Professor prof = new Professor();

        prof.setId(id);
        prof.setNome(nome);
        prof.setCpf(cpf);
        prof.setEmail(email);
        prof.setDataNascimento(dataNascimento);
        prof.setTelefone(telefone);
        prof.setStatus(true);
        prof.setIdAcesso(idAcesso);
        prof.setSenha("");
        return prof;
    }
}
