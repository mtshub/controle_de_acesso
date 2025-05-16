package com.senai.controle_de_acesso.application.services.curso;

import com.senai.controle_de_acesso.application.dto.curso.CursoDTO;
import com.senai.controle_de_acesso.application.dto.usuarios.UsuarioDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.repositories.curso.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepo;

    public void cadastrarCurso(CursoDTO dto) {
        cursoRepo.save(dto.fromDTO());
    }

    public List<CursoDTO> listarCursos() {
        return cursoRepo.findAll().stream()
                .map(CursoDTO::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<CursoDTO> buscarPorId(Long id) {
        return cursoRepo.findById(id).map(CursoDTO::toDTO);
    }

    public boolean atualizarCurso(Long id, CursoDTO dto) {
        return cursoRepo.findById(id).map(curso -> {
            Curso cursoAtualizado = dto.fromDTO();
            curso.setTipoDeCurso(dto.tipoCurso());
            curso.setTitulo(dto.nome());

            cursoRepo.save(curso);
            return true;
        }).orElse(false);
    }

    public boolean deletarCurso(Long id) {
        if (cursoRepo.existsById(id)) {
            cursoRepo.deleteById(id);
            return true;
        }
        return false;
    }
}






