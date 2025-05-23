package com.senai.controle_de_acesso.domain.entities.turma.horario;

import com.senai.controle_de_acesso.domain.enums.DiasSemanais;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class AulasDoDia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private DiasSemanais diaDaSemana;

    @ManyToOne
    @JoinColumn(name = "horario_id")
    private HorarioBase horario;

    @OneToMany(mappedBy = "aulasDia", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "ordem")
    private List<Aula> aulas;
}
