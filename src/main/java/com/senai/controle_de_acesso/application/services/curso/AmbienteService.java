package com.senai.controle_de_acesso.application.services.curso;

import com.senai.controle_de_acesso.application.dto.curso.AmbienteDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import com.senai.controle_de_acesso.domain.repositories.curso.AmbienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AmbienteService {

    @Autowired
    private AmbienteRepository ambienteRepo;

    public void cadastrarAmbiente(AmbienteDTO dto){
        Ambiente ambiente = new Ambiente();

        ambiente.setNome(dto.nome());

        ambienteRepo.save(ambiente);
    }

    public List<AmbienteDTO> listarAmbiente(){
        return ambienteRepo.findAll().stream().map(ambiente -> new AmbienteDTO(
                ambiente.getNome()
        )).toList();
    }

    public Optional <AmbienteDTO> buscarPorId(Long id){
        return ambienteRepo.findById(id).map(ambiente -> new AmbienteDTO(
                ambiente.getNome()
        ));
    }

    public boolean atualizarAmbiente(Long id, AmbienteDTO dto){
        return ambienteRepo.findById(id).map(ambiente -> {
            ambiente.setNome(dto.nome());
            ambienteRepo.save(ambiente);
            return true;
        }).orElse(false);
    }

    public boolean deletarAmbiente(Long id){
        if (ambienteRepo.existsById(id)) {
            ambienteRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
