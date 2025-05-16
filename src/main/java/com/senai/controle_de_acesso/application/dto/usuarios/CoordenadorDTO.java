package com.senai.controle_de_acesso.application.dto.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;

import java.time.LocalDate;

public record CoordenadorDTO(
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        String status
) {
    public static CoordenadorDTO toDTO(Coordenador coordenador){
        return new CoordenadorDTO(
                coordenador.getNome(),
                coordenador.getCpf(),
                coordenador.getTelefone(),
                coordenador.getDataNascimento(),
                coordenador.getEmail(),
                coordenador.getTipoStatus()
        );
    }

    public Coordenador fromDTO(){
        Coordenador coordenador = new Coordenador();

        coordenador.setNome(nome);
        coordenador.setCpf(cpf);
        coordenador.setTelefone(telefone);
        coordenador.setDataNascimento(dataNascimento);
        coordenador.setEmail(email);
        coordenador.setStatus(true);

        return coordenador;
    }
}
