package com.senai.controle_de_acesso.application.dto.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;

public record OcorrenciaDTO(
        Long id,
        TipoDeOcorrencia tipo,
        String descricao,
        StatusDaOcorrencia status,
        LocalDateTime dataHoraCriacao,
        LocalDateTime dataHoraConclusao,
        Long alunoId,
        Long professorResponsavelId
) {
    public static OcorrenciaDTO toDTO(Ocorrencia ocorrencia){
        return new OcorrenciaDTO(
                ocorrencia.getId(),
                ocorrencia.getTipo(),
                ocorrencia.getDescricao(),
                ocorrencia.getStatus(),
                ocorrencia.getDataHoraCriacao(),
                ocorrencia.getDataHoraConclusao(),
                ocorrencia.getAluno() != null ? ocorrencia.getAluno().getId() : null,
                ocorrencia.getProfessorResponsavel() != null ? ocorrencia.getProfessorResponsavel().getId() : null
        );
    }

    public Ocorrencia fromDTO(){
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setId(id);
        ocorrencia.setTipo(tipo);
        ocorrencia.setDescricao(descricao);
        ocorrencia.setStatus(status);
        ocorrencia.setDataHoraCriacao(dataHoraCriacao);
        ocorrencia.setDataHoraConclusao(dataHoraConclusao);

        if (alunoId != null) {
            Aluno aluno = new Aluno();
            aluno.setId(alunoId);
            ocorrencia.setAluno(aluno);
        }

        if (professorResponsavelId != null) {
            Professor professor = new Professor();
            professor.setId(professorResponsavelId);
            ocorrencia.setProfessorResponsavel(professor);
        }

        return ocorrencia;
    }
}
