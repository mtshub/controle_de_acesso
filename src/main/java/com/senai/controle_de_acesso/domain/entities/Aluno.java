package com.senai.controle_de_acesso.domain.entities;

import jakarta.persistence.Entity;

@Entity
public class Aluno extends Usuario{
    private String curso;

    public Aluno() {
    }

    public Aluno(Long id, Integer idAcesso, String nome, String telefone, String email, String foto, String curso) {
        super(id, idAcesso, nome, telefone, email, foto);
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
