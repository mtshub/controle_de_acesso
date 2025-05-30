package com.senai.controle_de_acesso.application.dto.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import com.senai.controle_de_acesso.domain.enums.TipoDeCurso;

import java.util.List;

public record CursoDTO(
        Long id,
        String titulo,
        TipoDeCurso tipoCurso,
        Integer cargaHoraria,
        Integer toleranciaMinutos,
        List<UnidadeCurricularDTO> unidadeCurricularDTOS
) {
    public static CursoDTO toDTO(Curso curso) {
        return new CursoDTO(
                curso.getId(),
                curso.getTitulo(),
                curso.getTipoDeCurso(),
                curso.getCargaHorario(),
                curso.getToleranciaMinutos(),
                curso.getUnidadeCurriculares()
                        .stream()
                        .map(UnidadeCurricularDTO::toDTO)
                        .toList()
        );
    }

    public Curso fromDTO() {
        Curso curso = new Curso();
        curso.setTitulo(this.titulo);
        curso.setTipoDeCurso(this.tipoCurso);
        curso.setCargaHorario(this.cargaHoraria);
        curso.setToleranciaMinutos(this.toleranciaMinutos);

        List<UnidadeCurriculares> ucs = this.unidadeCurricularDTOS
                .stream()
                .map(dto -> dto.fromDTO(curso))
                .toList();

        curso.setUnidadeCurriculares(ucs);

        return curso;
    }
}

