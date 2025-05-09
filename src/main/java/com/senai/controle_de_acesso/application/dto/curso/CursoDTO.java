package com.senai.controle_de_acesso.application.dto.curso;

public record CursoDTO(
        Long id,
        String titulo,
        String cargaHorario,
        String toleranciaMinutos,
        String qtdSemestres
        

) {
}
