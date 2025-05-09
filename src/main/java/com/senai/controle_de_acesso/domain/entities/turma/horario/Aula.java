package com.senai.controle_de_acesso.domain.entities.turma.horario;

import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import com.senai.controle_de_acesso.domain.entities.usuarios.Profressor;
import jakarta.persistence.*;

@Entity
public class Aula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private AulasDoDia aulasDia;

    @ManyToOne
    private UnidadeCurriculares unidadeCurriculares;

    @ManyToOne
    private Profressor profressor;

    @ManyToOne
    private Ambiente ambiente;
}
