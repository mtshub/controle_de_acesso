package com.senai.controle_de_acesso.application.dto.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.enums.TipoDeCurso;

public record CursoDTO(
        Long id,
        String nome,
        TipoDeCurso tipoCurso
) {
    public static CursoDTO toDTO(Curso curso) {
        return new CursoDTO(curso.getId(), curso.getTitulo(), curso.getTipoDeCurso());
    }

    public Curso fromDTO() {
        Curso curso = new Curso();

        curso.setId(id);
        curso.setTipoDeCurso(tipoCurso);
        curso.setTitulo(nome);

        return curso;
    }
}

