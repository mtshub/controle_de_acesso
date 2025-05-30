package com.senai.controle_de_acesso.application.dto.curso;


import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;

public record AmbienteDTO(
        Long id,
        String nome,
        boolean ativo
) {
    public static AmbienteDTO toDTO(Ambiente ambiente){
        return new AmbienteDTO(
                ambiente.getId(),
                ambiente.getNome(),
                ambiente.isAtivo()
        );
    }

    public Ambiente fromDTO() {


        return new Ambiente(id,nome,true);
    }
}