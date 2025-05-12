package com.senai.controle_de_acesso.application.dto.turma;


import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.enums.Periodos;
    public record TurmaDTO(
            Long id,
            String nome,
            Periodos periodos,
            String dataInicial,
            String horarioDeEntrada,
            Integer quantidadeDeSemestres,
            Integer quantidadeDeAulasPorDia
    ) {
        public static TurmaDTO toDTO(Turma turma) {
            return new TurmaDTO(
                    turma.getId(),
                    turma.getNome(),
                    turma.getPeriodos(),
                    turma.getDataInicial(),
                    turma.getHorarioDeEntrada(),
                    turma.getQuantidadeDeSemestres(),
                    turma.getQuantidadeDeAulasPorDia()
            );
        }

        public Turma fromDTO() {
            Turma turma = new Turma();
            turma.setId(id);
            turma.setNome(nome);
            turma.setPeriodos(periodos);
            turma.setDataInicial(dataInicial);
            turma.setHorarioDeEntrada(horarioDeEntrada);
            turma.setAtivo(true);
            turma.setQuantidadeDeSemestres(quantidadeDeSemestres);
            turma.setQuantidadeDeAulasPorDia(quantidadeDeAulasPorDia);
            return turma;
        }
    }



