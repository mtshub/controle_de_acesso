package com.senai.controle_de_acesso.domain.entities.turma;


import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioPadrao;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioSemanal;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Semestre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int numero;

    private String nomeDaTurma;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "horario_padrao_id")
    private HorarioPadrao horarioPadrao;

    @OneToMany(mappedBy = "semestre", cascade = CascadeType.ALL)
    private List<HorarioSemanal> horariosSemanais;

    @ManyToOne
    @JoinColumn(name = "sub_turma_id")
    private SubTurma subTurma;

}
