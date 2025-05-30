package com.senai.controle_de_acesso.domain.entities.turma.horario;

import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class HorarioPadrao extends HorarioBase {
    @OneToOne(mappedBy = "horarioPadrao")
    private Semestre semestre;
}
