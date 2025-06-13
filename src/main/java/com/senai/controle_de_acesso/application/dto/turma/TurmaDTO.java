package com.senai.controle_de_acesso.application.dto.turma;


import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.enums.Periodos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public record TurmaDTO(
            Long id,
            String siglaDaTurma,
            Periodos periodos,
            LocalDate dataInicial,
            LocalTime horarioDeEntrada,
            Integer quantidadeDeSemestres,
            Integer quantidadeDeAulasPorDia,
            Long cursoId
    ) {
        public static TurmaDTO toDTO(Turma turma) {
            return new TurmaDTO(
                    turma.getId(),
                    turma.getSiglaDaTurma(),
                    turma.getPeriodos(),
                    turma.getDataInicial(),
                    turma.getHorarioDeEntrada(),
                    turma.getQuantidadeDeSemestres(),
                    turma.getQuantidadeDeAulasPorDia(),
                    turma.getCurso() != null ? turma.getCurso().getId() : null
            );
        }

        public Turma fromDTO() {
            Turma turma = new Turma();
            turma.setSiglaDaTurma(siglaDaTurma);
            turma.setPeriodos(periodos);
            turma.setDataInicial(dataInicial);
            turma.setHorarioDeEntrada(horarioDeEntrada);
            turma.setQuantidadeDeSemestres(quantidadeDeSemestres);
            turma.setQuantidadeDeAulasPorDia(quantidadeDeAulasPorDia);
            return turma;
        }
    }



