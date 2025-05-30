package com.senai.controle_de_acesso.application.services.curso;

import com.senai.controle_de_acesso.application.dto.curso.CursoDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.entities.curso.UnidadeCurriculares;
import com.senai.controle_de_acesso.domain.repositories.curso.CursoRepository;
import com.senai.controle_de_acesso.domain.repositories.curso.UnidadeCurricularRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UnidadeCurricularRepository unidadeCurricularRepository;

    public CursoDTO cadastrarCurso(CursoDTO dto) {
        final Curso curso = cursoRepository.save(
                new Curso(
                        dto.titulo(),
                        dto.tipoCurso(),
                        dto.cargaHoraria(),
                        dto.toleranciaMinutos()
                )
        );

        List<UnidadeCurriculares> unidades = dto.unidadeCurricularDTOS()
                .stream()
                .map(
                        ucDto -> ucDto.fromDTO(curso)
                )
                .toList();

        unidadeCurricularRepository.saveAll(unidades);

        curso.setUnidadeCurriculares(unidades);

        return CursoDTO.toDTO(curso);
    }

    public List<CursoDTO> listarCursos() {
        return cursoRepository.findAll().stream().map(CursoDTO::toDTO).toList();
    }

    public Optional<CursoDTO> buscarPorId(Long id) {
        return cursoRepository.findById(id).map(CursoDTO::toDTO);
    }

    public CursoDTO atualizarCurso(Long id, CursoDTO dto) {
        Curso curso = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        curso.setTitulo(dto.titulo());
        curso.setTipoDeCurso(dto.tipoCurso());
        curso.setCargaHorario(dto.cargaHoraria());
        curso.setToleranciaMinutos(dto.toleranciaMinutos());

        final Curso cursoAtualizado = cursoRepository.save(curso);

        unidadeCurricularRepository.deleteAllByCursoId(curso.getId());

        List<UnidadeCurriculares> novasUCs = dto.unidadeCurricularDTOS()
                .stream()
                .map(ucDto -> ucDto.fromDTO(cursoAtualizado))
                .toList();

        unidadeCurricularRepository.saveAll(novasUCs);

        cursoAtualizado.setUnidadeCurriculares(novasUCs);

        return CursoDTO.toDTO(cursoAtualizado);
    }

    public boolean deletarCurso(Long id) {
        if (cursoRepository.existsById(id)) {
            unidadeCurricularRepository.deleteAllByCursoId(id);
            cursoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}






