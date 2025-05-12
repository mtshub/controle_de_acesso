package com.senai.controle_de_acesso.application.dto.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;

public record CursoDTO(
        Long id,
        String titulo,
        String cargaHorario,
        String toleranciaMinutos,
        String qtdSemestres
) {
    public static CursoDTO toDTO(Curso curso){
        return null;
    }
}
