package com.senai.controle_de_acesso.application.services.turma;

import com.senai.controle_de_acesso.application.dto.turma.TurmaDTO;
import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.repositories.turma.TurmaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TurmaService {
    @Autowired
    private TurmaRepository turmaRepository;

    public void cadastrarTurma(TurmaDTO dto) {
            turmaRepository.save(dto.fromDTO());
    }

    public Optional<TurmaDTO> buscarPorId(Long id) {
        return turmaRepository.findById(id)
                .map(TurmaDTO::toDTO);
    }

    public List<TurmaDTO> listarTodas() {
        return turmaRepository.findByAtivoTrue().stream()
                .filter(Turma::isAtivo)
                .map(TurmaDTO::toDTO)
                .collect(Collectors.toList());
    }


    public boolean atualizar(Long id, TurmaDTO dto) {
        return turmaRepository.findById(id).map(turma -> {
            turma.setNome(dto.nome());
            turma.setPeriodos(dto.periodos());
            turma.setDataInicial(dto.dataInicial());
            turma.setHorarioDeEntrada(dto.horarioDeEntrada());
            turma.setQuantidadeDeSemestres(dto.quantidadeDeSemestres());
            turma.setQuantidadeDeAulasPorDia(dto.quantidadeDeAulasPorDia());
            turmaRepository.save(turma);
            return true;
        }).orElse(false);
    }

    public boolean deletar(Long id) {
        return turmaRepository.findById(id).map(turma -> {
            turma.setAtivo(false); // inativa a turma
            turmaRepository.save(turma);
            return true;
        }).orElse(false);
    }

}