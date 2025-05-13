package com.senai.controle_de_acesso.application.dto.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;
import java.util.List;

public record AlunoDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario,
        String Status,
        List<Ocorrencia> ocorrencias,
        List<Justificativa> justificativas,
        List<SubTurma> subTurmas

) {
    public static AlunoDTO toDTO(Aluno aluno) {
        return new AlunoDTO(

                aluno.getId(),
                aluno.getNome(),
                aluno.getCpf(),
                aluno.getTelefone(),
                aluno.getDataNascimento(),
                aluno.getEmail(),
                aluno.getTipoDeUsuario(),
                aluno.getStatus()


                );
    }
}

