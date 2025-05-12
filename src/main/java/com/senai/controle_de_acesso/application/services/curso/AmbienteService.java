package com.senai.controle_de_acesso.application.services.curso;

import com.senai.controle_de_acesso.application.dto.curso.AmbienteDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import com.senai.controle_de_acesso.domain.repositories.curso.AmbienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AmbienteService {

    @Autowired
    private AmbienteRepository ambienteRepo;

    public void cadastrarAmbiente(AmbienteDTO dto) {
        ambienteRepo.save(dto.fromDTO());
    }

    public List<AmbienteDTO> listarAmbiente() {
        return ambienteRepo.findAll()
                .stream().map(AmbienteDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<AmbienteDTO> buscarPorId(Long id) {
        return ambienteRepo.findById(id)
                .map(AmbienteDTO::toDTO);
    }

    public boolean atualizarAmbiente(Long id, AmbienteDTO dto) {
        return ambienteRepo.findById(id).map(ambiente -> {
            Ambiente ambienteAtualizado = dto.fromDTO();
            ambiente.setNome(ambienteAtualizado.getNome());
            ambienteRepo.save(ambiente);
            return true;
        }).orElse(false);
    }

    public boolean deletarAmbiente(Long id) {
        if (ambienteRepo.existsById(id)) {
            ambienteRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
