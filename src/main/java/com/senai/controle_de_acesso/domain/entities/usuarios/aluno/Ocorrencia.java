package com.senai.controle_de_acesso.domain.entities.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Ocorrencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoDeOcorrencia tipo;

    private String descricao;

    @Enumerated(EnumType.STRING)
    private StatusDaOcorrencia status;

    private LocalDateTime dataHoraCriacao;
    private LocalDateTime dataHoraConclusao;

    @ManyToOne
    private Aluno aluno;

    private boolean ativo;

    @ManyToOne
    private Professor professorResponsavel;

    @ManyToOne
    private UnidadeCurriculares unidadeCurriculares;

}
