package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;
import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.JustificativaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JustificativaService {
    @Autowired
    JustificativaRepository justificativaRepository;

    @Autowired
    AlunoRepository alunoRepository;

    public void cadastrarJustificativa(JustificativaDTO dto) {
        Aluno aluno = null;
        if (dto.idAluno() != null) {
            aluno = alunoRepository.findById(dto.idAluno()).orElse(null);
        }
        justificativaRepository.save(dto.fromDTO(aluno));
    }




    public Optional<JustificativaDTO> buscarPorId(Long id) {
        return justificativaRepository.findById(id).map(JustificativaDTO::toDTO);
    }

    public List<JustificativaDTO> listarTodas() {
        return justificativaRepository.findAll().stream()
                .map(JustificativaDTO::toDTO)
                .collect(Collectors.toList());

    }

    public boolean atualizar(Long id, JustificativaDTO dto) {
        return justificativaRepository.findById(id).map(justificativa -> {
            justificativa.setTipo(dto.tipo());
            justificativa.setDescricao(dto.descricao());
            justificativa.setAnexo(dto.anexo());
            justificativa.setDataInicial(dto.dataInicial());
            justificativa.setQtdDias(dto.qtdDias());
            justificativa.setStatus(dto.status());
            return true;
        }).orElse(false);
    }


}
