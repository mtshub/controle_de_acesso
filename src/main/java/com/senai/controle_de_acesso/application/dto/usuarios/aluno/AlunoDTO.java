package com.senai.controle_de_acesso.application.dto.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;

import java.time.LocalDate;
import java.util.List;

public record AlunoDTO(
        Long id,
        String idAcesso,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        String status,
        List<Ocorrencia> ocorrencias,
        List<Justificativa> justificativas,
        List<SubTurma> subTurmas
) {
    public static AlunoDTO toDTO(Aluno aluno) {
        return new AlunoDTO(
                aluno.getId(),
                aluno.getIdAcesso(),
                aluno.getNome(),
                aluno.getCpf(),
                aluno.getTelefone(),
                aluno.getDataNascimento(),
                aluno.getEmail(),
                aluno.getTipoStatus(),  // Alterado para isStatus()
                aluno.getOcorrencias(),
                aluno.getJustificativas(),
                aluno.getSubTurmas()
        );
    }

    public Aluno fromDTO() {
        Aluno aluno = new Aluno(); // Declaração do objeto aluno
        aluno.setId(id);
        aluno.setIdAcesso(idAcesso);
        aluno.setNome(nome);
        aluno.setCpf(cpf);
        aluno.setTelefone(telefone);
        aluno.setDataNascimento(dataNascimento);
        aluno.setEmail(email);
        aluno.setStatus(true);
        aluno.setOcorrencias(ocorrencias);
        aluno.setJustificativas(justificativas);
        aluno.setSubTurmas(subTurmas);
        return aluno;
    }
}