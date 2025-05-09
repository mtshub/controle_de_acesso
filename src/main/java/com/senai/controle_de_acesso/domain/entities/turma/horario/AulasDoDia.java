package com.senai.controle_de_acesso.domain.entities.turma.horario;

import com.senai.controle_de_acesso.domain.enums.DiasSemanais;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class AulasDoDia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DiasSemanais diasSemanais;

    @ManyToOne
    private HorarioBase horario;

    @OneToMany(mappedBy = "aulasDia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Aula> aulas;

}
