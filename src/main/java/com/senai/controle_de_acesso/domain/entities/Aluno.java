package com.senai.controle_de_acesso.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "alunos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Aluno extends Usuario {


    @Column(nullable = false, length = 50)
    private String curso;
}