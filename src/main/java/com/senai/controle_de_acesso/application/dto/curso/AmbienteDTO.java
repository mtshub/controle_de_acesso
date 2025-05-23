package com.senai.controle_de_acesso.application.dto.curso;


import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;

public record AmbienteDTO(
        String nome
) {
    public static AmbienteDTO toDTO(Ambiente ambiente){
        return new AmbienteDTO(ambiente.getNome());
    }

    public Ambiente fromDTO() {
        Ambiente ambiente = new Ambiente();

        ambiente.setNome(nome);

        return ambiente;

    }
}