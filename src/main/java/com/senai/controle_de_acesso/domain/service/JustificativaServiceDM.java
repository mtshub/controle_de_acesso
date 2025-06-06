package com.senai.controle_de_acesso.domain.service;
import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;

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
import java.util.List;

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





    //AQV


    @Transactional
    public Justificativa atualizarStatus(Long id, StatusDaJustificativa novoStatus) {
        Justificativa justificativa = justificativaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Justificativa não encontrada com ID: " + id));

        if (justificativa.getStatus() != StatusDaJustificativa.AGUARDANDO_ANALISE) {
            throw new IllegalStateException("Somente justificativas com status 'AGUARDANDO_ANALISE' podem ser atualizadas.");
        }

        if (novoStatus != StatusDaJustificativa.APROVADO && novoStatus != StatusDaJustificativa.REPROVADO) {
            throw new IllegalArgumentException("Status inválido. Use APROVADO ou REPROVADO.");
        }

        justificativa.setStatus(novoStatus);
        return justificativaRepository.save(justificativa);
    }


    public List<JustificativaDTO> listarTodosAguardando() {
        List<Justificativa> pendentes = justificativaRepository.findTodasByStatus(StatusDaJustificativa.AGUARDANDO_ANALISE);
        return pendentes.stream()
                .map(JustificativaDTO::toDTO)
                .toList();
    }







    //Aluno

    @Transactional
    public Justificativa criarJustificativaDoAluno(JustificativaDTO dto) {
        Aluno aluno;

        if (dto.tipo() == TipoDeJustificativa.JUSTIFICATIVA_DE_ATRASO) {
            Ocorrencia ocorrencia = ocorrenciaRepository.findById(dto.idOcorrencia())
                    .orElseThrow(() -> new EntityNotFoundException("Ocorrência não encontrada com ID: " + dto.idOcorrencia()));

            aluno = ocorrencia.getAluno();
            if (aluno == null) {
                throw new IllegalStateException("A ocorrência não está vinculada a nenhum aluno.");
            }

        } else if (dto.tipo() == TipoDeJustificativa.JUSTIFICATIVA_DE_FALTA) {
            aluno = alunoRepository.findById(dto.idAluno())
                    .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com ID: " + dto.idAluno()));

        } else {
            throw new IllegalArgumentException("Tipo de justificativa inválido: " + dto.tipo());
        }

        Justificativa justificativa = dto.fromDTO(aluno);

        justificativa.setStatus(StatusDaJustificativa.AGUARDANDO_ANALISE);
        justificativa.setAluno(aluno);
        return justificativaRepository.save(justificativa);
    }

}
