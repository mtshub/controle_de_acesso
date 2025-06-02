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
    protected TipoDeUsuario tipo;
    @Column(name = "status")
    protected boolean status;
    protected String username;

    @ElementCollection(fetch = FetchType.EAGER)
    protected List<String> permissoes;

    public String getTipoStatus() {
        return status ? "Ativo" : "Inativo";
    }
}
