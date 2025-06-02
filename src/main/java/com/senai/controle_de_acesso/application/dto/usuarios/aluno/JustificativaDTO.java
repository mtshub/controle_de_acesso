package com.senai.controle_de_acesso.application.dto.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.enums.TipoDeJustificativa;

import java.time.LocalDate;

public record JustificativaDTO(
        Long id,
        TipoDeJustificativa tipo,
        String descricao,
        String anexo,
        LocalDate dataInicial,
        Integer qtdDias,
        StatusDaJustificativa status,
        Long idAluno,
        Long idOcorrencia
) {
    public static JustificativaDTO toDTO(Justificativa j) {
        return new JustificativaDTO(
                j.getId(),
                j.getTipo(),
                j.getDescricao(),
                j.getAnexo(),
                j.getDataInicial(),
                j.getQtdDias(),
                j.getStatus(),
                j.getAluno() != null ? j.getAluno().getId() : null,
                null
        );
    }

    public Justificativa fromDTO(Aluno aluno) {
        Justificativa justificativa = new Justificativa();
        justificativa.setId(id);
        justificativa.setTipo(tipo);
        justificativa.setDescricao(descricao);
        justificativa.setAnexo(anexo);
        justificativa.setDataInicial(dataInicial);
        justificativa.setQtdDias(qtdDias);
        justificativa.setStatus(status);
        justificativa.setAluno(aluno);
        return justificativa;
    }
}