package com.senai.controle_de_acesso.application.services.turma;

import com.senai.controle_de_acesso.application.dto.turma.TurmaDTO;
import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.repositories.turma.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TurmaService {
    @Autowired
    private TurmaRepository turmaRepository;

    public void cadastrarTurma(TurmaDTO dto) {
        Turma turma = new Turma();

        turma.setNome(dto.nome());
        turma.setPeriodos(dto.periodos());
        turma.setDataInicial(dto.dataInicial());
        turma.setHorarioDeEntrada(dto.horarioDeEntrada());
        turma.setQuantidadeDeSemestres(dto.quantidadeDeSemestres());
        turma.setQuantidadeDeAulasPorDia(dto.quantidadeDeAulasPorDia());

        turmaRepository.save(turma);
    }

    /*

    ISSO FOI FEITO PELO GPT ENTAO TO COMENTANDO PRA USAR DE EXEMPLO FUTURAMENTE BLABLABLABLABLABLA
    public List<TurmaDTO> listarTurmas() {
        return turmaRepository.findAll().stream()
                .map(turma -> new TurmaDTO(
                        turma.getId(),
                        turma.getNome(),
                        turma.getPeriodos(),
                        turma.getDataInicial(),
                        turma.getHorarioDeEntrada(),
                        turma.getQuantidadeDeSemestres(),
                        turma.getQuantidadeDeAulasPorDia()
                ))
                .collect(Collectors.toList());
    }

    public TurmaDTO buscarTurmaPorId(Long id) {
        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada"));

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

    public void atualizarTurma(Long id, TurmaDTO dto) {
        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada"));

        turma.setNome(dto.nome());
        turma.setPeriodos(dto.periodos());
        turma.setDataInicial(dto.dataInicial());
        turma.setHorarioDeEntrada(dto.horarioDeEntrada());
        turma.setQuantidadeDeSemestres(dto.quantidadeDeSemestres());
        turma.setQuantidadeDeAulasPorDia(dto.quantidadeDeAulasPorDia());

        turmaRepository.save(turma);
    }

    public void deletarTurma(Long id) {
        turmaRepository.deleteById(id);
    }*/
}