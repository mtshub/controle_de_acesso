package com.senai.controle_de_acesso.domain.entities.usuarios;


import com.senai.controle_de_acesso.application.dto.usuarios.UsuarioDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_usuario", discriminatorType = DiscriminatorType.STRING)
@Data
public abstract class Usuario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String idAcesso;
    protected String nome;
    protected String cpf;
    protected LocalDate dataNascimento;
    protected String telefone;
    protected String email;
    protected String senha;
    protected String foto;
    protected boolean status;


    @ElementCollection(fetch = FetchType.EAGER)
    protected List<String> permissoes;

    public TipoDeUsuario getTipoDeUsuario() {
        return switch (this) {
            case Aluno aluno -> TipoDeUsuario.ALUNO;
            case AQV aqv -> TipoDeUsuario.AQV;
            case Coordenador coordenador -> TipoDeUsuario.COORDENADOR;
            case Professor professor -> TipoDeUsuario.PROFESSOR;
            default -> throw new IllegalArgumentException("Tipo de suario invalido");
        };
    }

    public void atualizarUsuario(UsuarioDTO dto) {
        if(dto.nome() != null && !dto.nome().isBlank()) {
            this.nome = dto.nome();
        }

        if(dto.cpf() != null && !dto.cpf().isBlank()) {
            this.cpf = dto.cpf();
        }

        if(dto.dataNascimento() != null) {
            this.dataNascimento = dto.dataNascimento();
        }

        if(dto.email() != null && !dto.email().isBlank()) {
            this.email = dto.email();
        }

        if(dto.telefone() != null && !dto.telefone().isBlank()) {
            this.telefone = dto.telefone();
        }
    }

    public String getStatus() {
        return status ? "Ativo" : "Inativo";
    }
}
