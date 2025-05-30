package com.senai.controle_de_acesso.domain.entities.turma.horario;

import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Data
public class HorarioSemanal extends HorarioBase {
    private LocalDate semanaReferencia;

    @ManyToOne
    @JoinColumn(name = "semestre_id")
    private Semestre semestre;
}
