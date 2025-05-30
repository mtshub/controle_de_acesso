package com.senai.controle_de_acesso.domain.entities.usuarios;


import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_usuario", discriminatorType = DiscriminatorType.STRING)
@AllArgsConstructor
@Data
@NoArgsConstructor
public abstract class Usuario {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    protected String idAcesso;
    protected String nome;
    protected String cpf; //usar como login
    protected LocalDate dataNascimento;
    protected String telefone;
    protected String email;
    protected String senha;
    protected String foto;
    @Column(name = "status")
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

    public String getTipoStatus() {
        return status ? "Ativo" : "Inativo";
    }
}
