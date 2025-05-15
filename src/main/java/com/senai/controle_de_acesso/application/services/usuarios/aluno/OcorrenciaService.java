package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class OcorrenciaService {
    @Autowired
    private OcorrenciaRepository ocorrenciaRepository;

    public void cadastrarOcorrencia(OcorrenciaDTO dto){
        ocorrenciaRepository.save(dto.fromDTO());
    }
/*
    public Optional
*/



}
