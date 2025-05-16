package com.senai.controle_de_acesso.application.services.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.AqvDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.repositories.usuarios.AqvRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AqvService {
    @Autowired
    private AqvRepository aqvRepository;

    public void cadastrarAQV(AqvDTO dto) {
        aqvRepository.save(dto.fromDTO());
    }

    public List<AqvDTO> listarAQVsAtivos() {
        return aqvRepository.findAllByStatusTrue().stream()
                .map(AqvDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AqvDTO> listarPorIdAtivo(Long id) {
        return aqvRepository.findById(id).filter(AQV::isStatus).map(AqvDTO::toDTO);
    }

    public boolean atualizarAQV(Long id, AqvDTO dto) {
        return aqvRepository.findById(id).map(
                aqv -> {
                    atualizarInformacoes(aqv, dto);
                    aqvRepository.save(aqv);
                    return true;
                }
        ).orElse(false);
    }

    public boolean deletarAQV(Long id) {
        return aqvRepository.findById(id).map(
                aqv -> {
                    aqv.setStatus(false);
                    aqvRepository.save(aqv);
                    return true;
                }
        ).orElse(false);
    }

    private void atualizarInformacoes(AQV aqv, AqvDTO dto) {
        if(dto.nome() != null && !dto.nome().isBlank()) {
            aqv.setNome(dto.nome());
        }

        if(dto.cpf() != null && !dto.cpf().isBlank()) {
            aqv.setCpf(dto.cpf());
        }

        if(dto.dataNascimento() != null) {
            aqv.setDataNascimento(dto.dataNascimento());
        }

        if(dto.email() != null && !dto.email().isBlank()) {
            aqv.setEmail(dto.email());
        }

        if(dto.telefone() != null && !dto.telefone().isBlank()) {
            aqv.setTelefone(dto.telefone());
        }
    }
}
