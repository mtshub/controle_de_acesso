package com.senai.controle_de_acesso.domain.service;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.application.services.turma.SemestreService;
import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import com.senai.controle_de_acesso.domain.entities.turma.horario.*;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.DiasSemanais;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.repositories.turma.SemestreRepository;
import com.senai.controle_de_acesso.domain.repositories.turma.horario.HorarioPadraoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;
import java.util.Optional;

import static java.time.temporal.ChronoUnit.MONTHS;

@Service
public class OcorrenciaServiceDomain {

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
    private SemestreRepository semestreRepository;

    @Autowired
    private HorarioPadraoRepository horarioPadraoRepository;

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

    public void criarOcorrenciaDeSaida(OcorrenciaDTO dto,Long idAluno) {
        Aluno aluno = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
    }

    public void confirmarCiencia(OcorrenciaDTO dto) {
        Ocorrencia ocorrencia = ocorrenciaRepository.findById(dto.id()).orElseThrow(() -> new RuntimeException("Ocorrência não encontrada"));

        mudarStatusEEnviarOcorrencia(StatusDaOcorrencia.APROVADO, ocorrencia.getAluno(), ocorrencia);
        mudarStatusEEnviarOcorrencia(ocorrencia.getStatus(), ocorrencia.getProfessorResponsavel(), ocorrencia);
    }

    public Optional<Aluno> encontrarAlunoPorIdAcesso(String idAcesso) {
        return alunoRepository.findByIdAcesso(idAcesso);
    }

    public boolean verificarEntradaPosTerminoAulas(Aluno aluno, LocalDateTime entradaAluno) {
        LocalTime horarioDeEntradaTurma = aluno.getSubTurma().getTurma().getHorarioDeEntrada();
        int tempoAula = aluno.getSubTurma().getTurma().getCurso().getTipoDeCurso().getMinutosPorAula();
        int qtdAulasDia = aluno.getSubTurma().getTurma().getQuantidadeDeAulasPorDia();
        LocalTime fimAulasDoDia = horarioDeEntradaTurma.plusMinutes((long) tempoAula * qtdAulasDia);

        return entradaAluno.toLocalTime().isAfter(fimAulasDoDia);
    }

    public boolean verificarAtraso(Aluno aluno, LocalDateTime entradaAluno) {
        LocalTime horarioDeEntradaTurma = aluno.getSubTurma().getTurma().getHorarioDeEntrada();
        LocalTime horaEntradaAluno = entradaAluno.toLocalTime();
        Integer tolerancia = aluno.getSubTurma().getTurma().getCurso().getToleranciaMinutos();

        return horaEntradaAluno.isAfter(horarioDeEntradaTurma.plusMinutes(tolerancia));
    }

    private Optional<HorarioSemanal> pegarHorarioSemanal(Aluno aluno) {
        System.out.println("entrou no horario semanal");
        LocalDate segundaDaSemanaAtual = LocalDate.now().with(DayOfWeek.MONDAY);

        Optional<Semestre> semestreOpt = semestreRepository.findBySubTurma(aluno.getSubTurma());

        if (semestreOpt.isPresent()) {
            Semestre semestre = semestreOpt.get();

            for (HorarioSemanal horarioSemanal : semestre.getHorariosSemanais()) {
                if (horarioSemanal.getSemanaReferencia().equals(segundaDaSemanaAtual)) {
                    return Optional.of(horarioSemanal);
                }
            }
        }

        System.out.println("não tem horario semanal");
        return Optional.empty();
    }

    @Transactional
    public Aula aulaAtual(Aluno aluno, LocalDateTime entradaAluno) {
        Optional<HorarioSemanal> horaSemanaOpt = pegarHorarioSemanal(aluno);

        Optional<Semestre> semestreOpt = semestreRepository.findBySubTurma(aluno.getSubTurma());

        if (semestreOpt.isPresent()) {
            Semestre semestre = semestreOpt.get();
            HorarioPadrao horarioPadrao = semestre.getHorarioPadrao();

            LocalTime horarioDeEntradaTurma = aluno.getSubTurma().getTurma().getHorarioDeEntrada();

            int tempoAula = aluno.getSubTurma().getTurma().getCurso().getTipoDeCurso().getMinutosPorAula();

            long minutosAposEntrada = Duration.between(horarioDeEntradaTurma, entradaAluno).toMinutes();

            int indiceAula = (int) minutosAposEntrada / tempoAula;
            DayOfWeek diaAtual = entradaAluno.getDayOfWeek();

            if (horaSemanaOpt.isPresent()) {
                HorarioSemanal horarioSemanal = horaSemanaOpt.get();

                return verificarUC(horarioSemanal, diaAtual, indiceAula);
            }

            return verificarUC(horarioPadrao, diaAtual, indiceAula);
        }
        return null;
    }

    private Aula verificarUC(HorarioBase horarioBase, DayOfWeek diaAtual, int idAula) {
        for (AulasDoDia aulasDoDia : horarioBase.getListaDeAulasDoDia()) {
            if (aulasDoDia.getDiaDaSemana().equals(converterDayOfWeekParaPT(diaAtual))) {
                return aulasDoDia.getAulas().get(idAula);
            }
        }
        return null;
    }

    public DiasSemanais converterDayOfWeekParaPT(DayOfWeek diaAtual) {
        return switch (diaAtual) {
            case MONDAY -> DiasSemanais.SEGUNDA_FEIRA;
            case TUESDAY -> DiasSemanais.TERCA_FEIRA;
            case WEDNESDAY -> DiasSemanais.QUARTA_FEIRA;
            case THURSDAY -> DiasSemanais.QUINTA_FEIRA;
            case FRIDAY -> DiasSemanais.SEXTA_FEIRA;
            default -> throw new IllegalArgumentException("Dia não suportado: " + diaAtual);
        };
    }

    public void mudarStatusEEnviarOcorrencia(StatusDaOcorrencia status, Usuario usuarioDestino, Ocorrencia ocorrencia) {
        ocorrencia.setStatus(status);
        ocorrenciaRepository.save(ocorrencia);
        messagingTemplate.convertAndSendToUser(
                usuarioDestino.getUsername(),
                "/queue/ocorrencia",
                OcorrenciaDTO.toDTO(ocorrencia)
        );
    }
}