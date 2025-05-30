package com.senai.controle_de_acesso.application.dto.curso;

import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;

public record UnidadeCurricularDTO(
        Long id,
        String nome,
        Integer cargaHoraria
) {
    public  static UnidadeCurricularDTO toDTO(UnidadeCurriculares uc){
        return new UnidadeCurricularDTO(
                uc.getId(),
                uc.getNome(),
                uc.getCargaHorariaTotal()
        );
    }


    public UnidadeCurriculares fromDTO (Curso curso){
        UnidadeCurriculares uc = new UnidadeCurriculares();
        uc.setNome(this.nome);
        uc.setCargaHorariaTotal(this.cargaHoraria);
        uc.setCurso(curso);
        return uc;
    }

}

