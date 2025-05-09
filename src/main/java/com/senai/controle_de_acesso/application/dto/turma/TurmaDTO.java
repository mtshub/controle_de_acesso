package com.senai.controle_de_acesso.application.dto.turma;


import com.senai.controle_de_acesso.domain.enums.Periodos;

public record TurmaDTO(
        Long id,
        String nome,
        Periodos periodos,
        String dataInicial,
        String horarioDeEntrada,
        int quantidadeDeSemestres,
        int quantidadeDeAulasPorDia
) {
}
