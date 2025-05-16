package com.senai.controle_de_acesso.application.services.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.CoordenadorDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.Coordenador;
import com.senai.controle_de_acesso.domain.repositories.usuarios.CoordenadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CoordenadorService {
    @Autowired
    private CoordenadorRepository coordenadorRepo;

    public void cadastrarCoordenador(CoordenadorDTO dto){
        coordenadorRepo.save(dto.fromDTO());
    }

    public List<CoordenadorDTO> listarCoordenadorAtivo(){
        return coordenadorRepo.findByStatusTrue()
                .stream().map(CoordenadorDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<CoordenadorDTO> buscarPorId(Long id){
        return coordenadorRepo.findById(id).map(CoordenadorDTO::toDTO);
    }

    public boolean atualizarCoordenador(Long id, CoordenadorDTO dto){
        return coordenadorRepo.findById(id).map(
                coordenador -> {
                    Coordenador coordenadorAtualizado = dto.fromDTO();
                    coordenador.setNome(coordenadorAtualizado.getNome());
                    coordenador.setCpf(coordenadorAtualizado.getCpf());
                    coordenador.setTelefone(coordenadorAtualizado.getTelefone());
                    coordenador.setDataNascimento(coordenadorAtualizado.getDataNascimento());
                    coordenador.setEmail(coordenadorAtualizado.getEmail());
                    coordenadorRepo.save(coordenador);
                    return true;
                }
        ).orElse(false);
    }

    public boolean inativar(Long id){
        return coordenadorRepo.findById(id).map(
                coordenador -> {
                    coordenador.setStatus(false);
                    coordenadorRepo.save(coordenador);
                    return true;
                }
        ).orElse(false);
    }
}
