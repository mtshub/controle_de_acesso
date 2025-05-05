package com.senai.controle_de_acesso.domain.entities.turma.horario;

import jakarta.persistence.Entity;

import java.time.LocalDate;
@Entity
public class HorarioSemanal extends HorarioBase{
    private LocalDate semanaReferencia;
}
