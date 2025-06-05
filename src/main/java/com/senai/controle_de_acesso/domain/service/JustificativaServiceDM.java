package com.senai.controle_de_acesso.domain.service;
import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.enums.TipoDeJustificativa;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.JustificativaRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class JustificativaServiceDM {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private OcorrenciaRepository ocorrenciaRepository;

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JustificativaRepository justificativaRepository;



    /* atualizar da AQV usar @Transactional */


    @Transactional
    public Justificativa criarJustificativaDeAtraso(JustificativaDTO dto,Ocorrencia ocorrencia) {
        //primeira coisa procurar no repository dto.ocorerncia

        Ocorrencia ocorrencia = ocorrenciaRepository.findById(dto.idOcorrencia())
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com ID: " + dto.idOcorrencia()));

        if (dto.idAluno() == null) {
            throw new IllegalArgumentException("ID do aluno não pode ser nulo");
        }

        Aluno aluno = alunoRepository.findById(dto.idAluno()) //fazer como está aqui
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com ID: " + dto.idAluno()));

        Justificativa justificativa = dto.fromDTO(aluno);

        justificativa.setTipo(TipoDeJustificativa.JUSTIFICATIVA_DE_ATRASO);
        justificativa.setStatus(StatusDaJustificativa.AGUARDANDO_ANALISE);
        justificativa.setAluno(aluno);

        return justificativaRepository.save(justificativa);
    }


}
