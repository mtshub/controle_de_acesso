package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.AlunoDTO;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AlunoService {
    @Autowired
    private AlunoRepository alunoRepository;

    public void cadastrarAluno(AlunoDTO dto) {
        alunoRepository.save(dto.fromDTO());
    }

    public List<AlunoDTO> listarUsuarios() {
        return alunoRepository.findAll().stream()
                .map(AlunoDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AlunoDTO> listarPorId(Long id) {
        return alunoRepository.findById(id).map(AlunoDTO::toDTO);
    }

    public boolean atualizarAluno(Long id, AlunoDTO AlunoDTO) {
        return alunoRepository.findById(id).map(
                aluno -> {
                    aluno.atualizarAluno(AlunoDTO);
                    alunoRepository.save(aluno);
                    return true;
                }
        ).orElse(false);
    }

    public boolean deletarAluno(Long id) {
        return alunoRepository.findById(id).map(
                aluno -> {
                    aluno.setStatus(false);
                    alunoRepository.save(aluno);
                    return true;
                }
        ).orElse(false);
    }
