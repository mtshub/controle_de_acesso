package com.senai.controle_de_acesso.domain.service;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import com.senai.controle_de_acesso.domain.entities.turma.horario.HorarioSemanal;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class OcorrenciaServiceDM {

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

    @Transactional
    public void solicitarSaidaAntecipada(OcorrenciaDTO dto) {
        Aluno aluno = alunoRepository.findById(dto.alunoId()).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Ocorrencia ocorrencia = dto.fromDTO();

        ocorrencia.setStatus(StatusDaOcorrencia.AGUARDANDO);
        ocorrencia.setDataHoraCriacao(LocalDateTime.now());
        ocorrencia.setAluno(aluno);
        ocorrencia.setTipo(TipoDeOcorrencia.SAIDA_ANTECIPADA);

        Ocorrencia saved = ocorrenciaRepository.save(ocorrencia);

        messagingTemplate.convertAndSend("/topic/aqv", OcorrenciaDTO.toDTO(saved));
    }

    public void decidirSaida(OcorrenciaDTO dto) {
        Ocorrencia ocorrencia = ocorrenciaRepository.findById(dto.id()).orElseThrow(() -> new RuntimeException("Ocorrência não encontrada"));

        if (dto.status() == StatusDaOcorrencia.REPROVADO) {
            ocorrencia.setStatus(StatusDaOcorrencia.REPROVADO);
            ocorrenciaRepository.save(ocorrencia);
            messagingTemplate.convertAndSend("/topic/aluno/" + ocorrencia.getAluno().getId(), OcorrenciaDTO.toDTO(ocorrencia));
            return;
        }

        ocorrencia.setStatus(StatusDaOcorrencia.AGUARDANDO_CIENCIA_PROFESSOR);

        Professor professor = professorRepository.findFirstByOrderByIdAsc().orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        ocorrencia.setProfessorResponsavel(professor);
        Ocorrencia saved = ocorrenciaRepository.save(ocorrencia);

        messagingTemplate.convertAndSend("/topic/professor/" + professor.getId(), OcorrenciaDTO.toDTO(saved));
    }

    public void confirmarCiencia(OcorrenciaDTO dto) {
        Ocorrencia ocorrencia = ocorrenciaRepository.findById(dto.id()).orElseThrow(() -> new RuntimeException("Ocorrência não encontrada"));

        ocorrencia.setStatus(StatusDaOcorrencia.APROVADO);
        Ocorrencia saved = ocorrenciaRepository.save(ocorrencia);

        messagingTemplate.convertAndSend("/topic/aluno/" + ocorrencia.getAluno().getId(), OcorrenciaDTO.toDTO(saved));
    }

    public void criarOcorrenciaDeAtraso(String idAcesso, LocalTime horarioEntrada) {
        Optional<Aluno> alunoOpt = encontrarAlunoPorIdAcesso(idAcesso);

        if(alunoOpt.isPresent()) {
            Aluno aluno = alunoOpt.get();

            if(verificarAtraso(aluno, horarioEntrada)) {

            }

        }

        System.out.println(idAcesso);
    }

    private Optional<Aluno> encontrarAlunoPorIdAcesso(String idAcesso) {
        return alunoRepository.findByIdAcesso(idAcesso);
    }

    private boolean verificarAtraso(Aluno aluno, LocalTime entradaAluno) {
        LocalTime horarioDeEntradaTurma = aluno.getSubTurma().getTurma().getHorarioDeEntrada();
        Integer tolerancia = aluno.getSubTurma().getTurma().getCurso().getToleranciaMinutos();

        return entradaAluno.isAfter(horarioDeEntradaTurma.plusMinutes(tolerancia));
    }

    private Optional<HorarioSemanal> pegarHorarioSemanal(Aluno aluno) {
        LocalDate segundaDaSemanaAtual = LocalDate.now().with(DayOfWeek.MONDAY);

        for(Semestre semestre : aluno.getSubTurma().getSemestres()) {
            for(HorarioSemanal horarioSemanal : semestre.getHorariosSemanais()) {
                if(horarioSemanal.getSemanaReferencia().equals(segundaDaSemanaAtual)) {
                    return Optional.of(horarioSemanal);
                }
            }
        }

        return Optional.empty();
    }

}