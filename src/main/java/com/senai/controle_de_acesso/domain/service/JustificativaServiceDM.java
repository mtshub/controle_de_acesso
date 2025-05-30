package com.senai.controle_de_acesso.domain.service;
import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.enums.TipoDeJustificativa;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.AlunoRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.JustificativaRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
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


    public void criarJustificativaDeAtraso(String idAcesso, JustificativaDTO dto) {
        usuarioRepository.findByIdAcesso(idAcesso).ifPresent(usuario -> {
            if (usuario instanceof Aluno aluno) {
                Justificativa justificativa = dto.fromDTO();
                justificativa.setAluno(aluno);
                justificativaRepository.save(justificativa);

                System.out.println("Justificativa de atraso criada para o aluno: " + aluno.getNome());
            } else {
                System.out.println("Usuário não é um aluno.");
            }
        });
    }

}
