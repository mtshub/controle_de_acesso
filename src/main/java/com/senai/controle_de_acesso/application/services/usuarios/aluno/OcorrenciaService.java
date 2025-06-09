package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.domain.entities.turma.horario.Aula;
import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.enums.StatusDaOcorrencia;
import com.senai.controle_de_acesso.domain.enums.TipoDeOcorrencia;
import com.senai.controle_de_acesso.domain.repositories.usuarios.AqvRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import com.senai.controle_de_acesso.domain.service.OcorrenciaServiceDomain;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OcorrenciaService {

    @Autowired
    private OcorrenciaRepository ocorrenciaRepository;

    @Autowired
    private OcorrenciaServiceDomain ocorrenciaServiceDomain;

    @Autowired
    private AqvRepository aqvRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void cadastrarOcorrencia(OcorrenciaDTO dto) {
        ocorrenciaRepository.save(dto.fromDTO());
    }

    public Optional<OcorrenciaDTO> buscarPorId(Long id) {
        return ocorrenciaRepository.findById(id).map(OcorrenciaDTO::toDTO);
    }

    public List<OcorrenciaDTO> listarTodas() {
        return ocorrenciaRepository.findAll().stream()
                .map(OcorrenciaDTO::toDTO)
                .collect(Collectors.toList());
    }

    public boolean atualizar(Long id, OcorrenciaDTO dto) {
        return ocorrenciaRepository.findById(id).map(ocorrencia -> {
            ocorrencia.setTipo(dto.tipo());
            ocorrencia.setDescricao(dto.descricao());
            ocorrencia.setStatus(dto.status());
            ocorrencia.setDataHoraCriacao(dto.dataHoraCriacao());
            ocorrencia.setDataHoraConclusao(dto.dataHoraConclusao());
            ocorrenciaRepository.save(ocorrencia);
            return true;
        }).orElse(false);
    }

    @Transactional
    public void criarOcorrenciaDeAtraso(String idAcesso) {
        LocalDateTime horarioEntrada = LocalDateTime.now();
        System.out.println("aluno passou: " + horarioEntrada + " / " + idAcesso);
        Optional<Aluno> alunoOpt = ocorrenciaServiceDomain.encontrarAlunoPorIdAcesso(idAcesso);

        if(alunoOpt.isPresent()) {
            Aluno aluno = alunoOpt.get();
            System.out.println("aluno encontrado: " + aluno.getNome());

            if(ocorrenciaServiceDomain.verificarAtraso(aluno, horarioEntrada)) {
                System.out.println("atrasado");
                AQV aqv = aqvRepository.findFirstByOrderByIdAsc().orElseThrow(() -> new RuntimeException("AQV não encontrada"));
                System.out.println("aqv: " + aqv.getNome());

                Ocorrencia ocorrencia = new Ocorrencia();
                ocorrencia.setAluno(aluno);
                System.out.println("ocorrencia criada: " + ocorrencia.getAluno().getNome());

                Aula aulaAtual = ocorrenciaServiceDomain.aulaAtual(aluno, horarioEntrada);
                System.out.println("aula: " + aulaAtual.getProfessor().getNome());

                ocorrencia.setProfessorResponsavel(aulaAtual.getProfessor());

                System.out.println(ocorrencia.getProfessorResponsavel().getNome());

                ocorrencia.setTipo(TipoDeOcorrencia.ATRASO);

                System.out.println("horario de entrada do aluno: " + horarioEntrada);
                ocorrencia.setDataHoraCriacao(horarioEntrada);

                ocorrencia.setUnidadeCurricular(aulaAtual.getUnidadeCurricular());

                System.out.println("tudo certo");
                ocorrenciaRepository.save(ocorrencia);

                ocorrenciaServiceDomain.mudarStatusEEnviarOcorrencia(StatusDaOcorrencia.AGUARDANDO, aqv, ocorrencia);
            }

        }

        System.out.println(idAcesso);
    }

}




