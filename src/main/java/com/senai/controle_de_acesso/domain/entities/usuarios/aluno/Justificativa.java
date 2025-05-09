package com.senai.controle_de_acesso.domain.entities.usuarios.aluno;

import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.enums.TipoJustificativa;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Justificativa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private TipoJustificativa tipo;

    private String descricao;
    private String anexo;
    private LocalDate dataInicial;
    private Integer qtdDias;

    @Enumerated(EnumType.STRING)
    private StatusDaJustificativa status;

    @ManyToOne
    private Aluno aluno;
}
