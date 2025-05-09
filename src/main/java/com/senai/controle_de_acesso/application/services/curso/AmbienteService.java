package com.senai.controle_de_acesso.application.services.curso;

import com.senai.controle_de_acesso.application.dto.curso.AmbienteDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Ambiente;
import com.senai.controle_de_acesso.domain.repositories.curso.AmbienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AmbienteService {

    @Autowired
    private AmbienteRepository ambienteRepo;

    public void cadastrarAmbiente(AmbienteDTO dto){
        Ambiente ambiente = new Ambiente();

        ambiente.setNome(dto.nome());

        ambienteRepo.save(ambiente);
    }
}
