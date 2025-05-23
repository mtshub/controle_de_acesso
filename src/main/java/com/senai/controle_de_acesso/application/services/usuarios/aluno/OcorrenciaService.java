package com.senai.controle_de_acesso.application.services.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Ocorrencia;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.aluno.OcorrenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OcorrenciaService {
    @Autowired
    private OcorrenciaRepository ocorrenciaRepository;

    @Autowired
    private UsuarioRepository usuarioRepo;

    public void cadastrarOcorrencia(OcorrenciaDTO dto) {
        ocorrenciaRepository.save(dto.fromDTO());
    }

    public Optional<OcorrenciaDTO> buscarPorId(Long id) {
        return ocorrenciaRepository.findById(id).map(OcorrenciaDTO::toDTO);
    }

    public List<OcorrenciaDTO> listarTodas() {
        return ocorrenciaRepository.findByAtivoTrue().stream()
                .filter(Ocorrencia::isAtivo)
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

    public boolean deletar(Long id) {
        return ocorrenciaRepository.findById(id).map(ocorrencia -> {
            ocorrencia.setAtivo(false);
            ocorrenciaRepository.save(ocorrencia);
            return true;
        }).orElse(false);
    }

    public void criarOcorrenciaDeAtraso(String idAcesso) {
        usuarioRepo.findByIdAcesso(idAcesso)
                .map(
                        usuario -> {
                            if (usuario instanceof Aluno aluno) {
                                System.out.println("É aluno");
                            }
                            return null;
                        }
                ).orElse("");

        System.out.println(idAcesso);
    }



//    private boolean testarSeAluno(Optional<Usuario> usuario) {
//        if(usuario.get() instanceof Aluno) {
//            return true;
//        }
//        return false;
//    }
}




