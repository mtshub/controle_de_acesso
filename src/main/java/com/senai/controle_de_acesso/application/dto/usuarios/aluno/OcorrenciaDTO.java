package com.senai.controle_de_acesso.application.dto.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;

import java.time.LocalDateTime;

public record OcorrenciaDTO(
        Long id,
        TipoDeOcorrencia tipo,
        String descricao,
        StatusDaOcorrencia status,
        LocalDateTime dataHoraCriacao,
        LocalDateTime dataHoraConclusao,
        Aluno aluno,
        boolean ativo,
        Professor professorResponsavel,
        UnidadeCurriculares unidadeCurriculares
) {
    public static OcorrenciaDTO toDTO(Ocorrencia ocorrencia){
        return new OcorrenciaDTO(
                ocorrencia.getId(),
                ocorrencia.getTipo(),
                ocorrencia.getDescricao(),
                ocorrencia.getStatus(),
                ocorrencia.getDataHoraCriacao(),
                ocorrencia.getDataHoraConclusao(),
                ocorrencia.getAluno(),
                ocorrencia.isAtivo(),
                ocorrencia.getProfessorResponsavel(),
                ocorrencia.getUnidadeCurriculares()
        );
    }

    public  Ocorrencia fromDTO(){
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setId(id);
        ocorrencia.setTipo(tipo);
        ocorrencia.setDescricao(descricao);
        ocorrencia.setStatus(status);
        ocorrencia.setDataHoraCriacao(dataHoraCriacao);
        ocorrencia.setDataHoraConclusao(dataHoraConclusao);
        ocorrencia.setAluno(aluno);
        ocorrencia.setAtivo(true);
        ocorrencia.setProfessorResponsavel(professorResponsavel);
        ocorrencia.setUnidadeCurriculares(unidadeCurriculares);
        return ocorrencia;
    }



}
