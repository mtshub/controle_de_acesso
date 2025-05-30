package com.senai.controle_de_acesso.domain.entities.usuarios;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalDate;
import java.util.List;

@Entity
@DiscriminatorValue("PROFESSOR")
public class Professor extends Usuario{
    public Professor(){}

    public Professor(Long id, String idAcesso, String nome, String cpf, LocalDate dataNascimento, String telefone, String email, String senha, String foto, boolean status, List<String> permissoes) {
        super(id, idAcesso, nome, cpf, dataNascimento, telefone, email, senha, foto, status, permissoes);
    }
}
