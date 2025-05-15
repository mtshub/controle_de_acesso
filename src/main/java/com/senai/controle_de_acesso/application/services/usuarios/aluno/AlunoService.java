package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.AlunoDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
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
        return alunoRepository.findAll().stream() // Usando findAll() em vez de findByAtivoTrue()
                .map(AlunoDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AlunoDTO> listarPorId(Long id) {
        return alunoRepository.findById(id)
                .map(AlunoDTO::toDTO); // Removeu a verificação de ativo para não depender de isAtivo()
    }

    public boolean atualizarAluno(Long id, AlunoDTO alunoDTO) {
        return alunoRepository.findById(id)
                .map(aluno -> {
                    // Atualização manual dos campos (sem depender de aluno.atualizarAluno())
                    aluno.setNome(alunoDTO.nome());
                    aluno.setCpf(alunoDTO.cpf());
                    aluno.setTelefone(alunoDTO.telefone());
                    aluno.setDataNascimento(alunoDTO.dataNascimento());
                    aluno.setEmail(alunoDTO.email());
                    // Assume-se que o status no DTO é String e na entidade é boolean
                    aluno.setStatus("true".equalsIgnoreCase(alunoDTO.status()));
                    alunoRepository.save(aluno);
                    return true;
                })
                .orElse(false);
    }

    public boolean deletarAluno(Long id) {
        return alunoRepository.findById(id)
                .map(aluno -> {
                    aluno.setStatus(false); // Assume que a entidade tem setStatus(boolean)
                    alunoRepository.save(aluno);
                    return true;
                })
                .orElse(false);
    }
}