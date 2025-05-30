package com.senai.controle_de_acesso.application.dto.turma;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;

public record SubTurmaDTO(
        Long id,
        String nome,
        Long Turmaid
) {
    public static SubTurmaDTO toDTO(SubTurma s){
        return new SubTurmaDTO(
                s.getId(),
                s.getNome(),
                s.getTurma().getId()
        );
    }

    public  SubTurma fromDTO() {
        SubTurma subTurma = new SubTurma();
        subTurma.setNome(nome);
        return subTurma;
    }
}
