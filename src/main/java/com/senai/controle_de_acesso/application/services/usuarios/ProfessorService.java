package com.senai.controle_de_acesso.application.services.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.ProfessorDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProfessorService {
    @Autowired
    private ProfessorRepository professorRepository;

    public void cadastrarProfessor(ProfessorDTO dto) {
        professorRepository.save(dto.fromDTO());
    }

    public List<ProfessorDTO> listarProfessoresAtivos() {
        return professorRepository.findAllByStatusTrue().stream()
                .map(ProfessorDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<ProfessorDTO> listarPorIdAtivo(Long id) {
        return professorRepository.findById(id).filter(Professor::isStatus).map(ProfessorDTO::toDTO);
    }

    public boolean atualizarProfessor(Long id, ProfessorDTO profDTO) {
        return professorRepository.findById(id).map(
                prof -> {
                    atualizarInformacoes(prof, profDTO);
                    professorRepository.save(prof);
                    return true;
                }
        ).orElse(false);
    }

    public boolean deletarProfessor(Long id) {
        return professorRepository.findById(id).map(
                prof -> {
                    prof.setStatus(false);
                    professorRepository.save(prof);
                    return true;
                }
        ).orElse(false);
    }

    private void atualizarInformacoes(Professor prof, ProfessorDTO dto) {
        if(dto.nome() != null && !dto.nome().isBlank()) {
            prof.setNome(dto.nome());
        }

        if(dto.cpf() != null && !dto.cpf().isBlank()) {
            prof.setCpf(dto.cpf());
        }

        if(dto.dataNascimento() != null) {
            prof.setDataNascimento(dto.dataNascimento());
        }

        if(dto.email() != null && !dto.email().isBlank()) {
            prof.setEmail(dto.email());
        }

        if(dto.telefone() != null && !dto.telefone().isBlank()) {
            prof.setTelefone(dto.telefone());
        }
    }
}
