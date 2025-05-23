package com.senai.controle_de_acesso.application.dto.turma;

import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;

public record SubTurmaDTO(
        Long id,
        String nome,
        Long Turmaid
) {
    public static SubTurmaDTO toDTO(SubTurma s){
        return new SubTurmaDTO(
                s.getId
        )
    }

}
