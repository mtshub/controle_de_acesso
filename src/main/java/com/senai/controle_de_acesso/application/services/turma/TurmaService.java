package com.senai.controle_de_acesso.application.services.turma;

import com.senai.controle_de_acesso.application.dto.turma.TurmaDTO;
import com.senai.controle_de_acesso.domain.entities.curso.Curso;
import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import com.senai.controle_de_acesso.domain.entities.turma.SubTurma;
import com.senai.controle_de_acesso.domain.entities.turma.Turma;
import com.senai.controle_de_acesso.domain.repositories.curso.CursoRepository;
import com.senai.controle_de_acesso.domain.repositories.turma.TurmaRepository;
import com.senai.controle_de_acesso.domain.service.HorarioService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TurmaService {
    @Autowired
    private TurmaRepository turmaRepository;
    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private HorarioService horarioService;


    public void cadastrarTurma(TurmaDTO dto) {

        Turma turma = dto.fromDTO();

        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));
        turma.setCurso(curso);

        SubTurma subTurma = new SubTurma();
        turma.setSubTurmas(new ArrayList<>());
        turma.getSubTurmas().add(subTurma);

        subTurma.setNome("Turma "+ turma.getSubTurmas().size());
        subTurma.setTurma(turma);

        Semestre semestre = new Semestre();
        subTurma.setSemestres(new ArrayList<>());
        subTurma.getSemestres().add(semestre);
        semestre.setNomeDaTurma(
                subTurma.getSemestres().size() +
                        subTurma.getTurma().getSiglaDaTurma() +
                        subTurma.getTurma().getPeriodos().getSigla()
        );

        semestre.setSubTurma(subTurma);
        semestre.setNumero(subTurma.getSemestres().size());

        semestre.setHorarioPadrao(horarioService.criarHorarioPadraoVazio(semestre));
        semestre.setHorariosSemanais(new ArrayList<>());

        turmaRepository.save(turma);
    }

    public Optional<TurmaDTO> buscarPorId(Long id) {
        return turmaRepository.findById(id)
                .map(TurmaDTO::toDTO);
    }

    public List<TurmaDTO> listarTodas() {
        return turmaRepository.findAll().stream()
                .map(TurmaDTO::toDTO).toList();
    }

    @Transactional
    public boolean atualizar(Long id, TurmaDTO dto) {
        Optional<Turma> optional = turmaRepository.findById(id);
        if (optional.isEmpty()) return false;

        Turma turma = optional.get();
        turma.setSiglaDaTurma(dto.siglaDaTurma());
        turma.setPeriodos(dto.periodos());
        turma.setDataInicial(dto.dataInicial());
        turma.setHorarioDeEntrada(dto.horarioDeEntrada());
        turma.setQuantidadeDeSemestres(dto.quantidadeDeSemestres());
        turma.setQuantidadeDeAulasPorDia(dto.quantidadeDeAulasPorDia());

        turmaRepository.save(turma);
        return true;
    }

    public boolean deletar(Long id) {
        Optional<Turma> optional = turmaRepository.findById(id);
        if (optional.isEmpty()) return false;
        turmaRepository.deleteById(id);
        return true;
    }

}