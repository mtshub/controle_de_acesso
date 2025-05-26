package com.senai.controle_de_acesso.domain.service;

import com.senai.controle_de_acesso.application.dto.turma.horarios.AulaDTO;
import com.senai.controle_de_acesso.application.dto.turma.horarios.AulasDoDiaDTO;
import com.senai.controle_de_acesso.domain.entities.turma.Semestre;
import com.senai.controle_de_acesso.domain.entities.turma.horario.*;
import com.senai.controle_de_acesso.domain.enums.DiasSemanais;
import com.senai.controle_de_acesso.domain.repositories.curso.AmbienteRepository;
import com.senai.controle_de_acesso.domain.repositories.curso.UnidadeCurricularRepository;
import com.senai.controle_de_acesso.domain.repositories.usuarios.ProfessorRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class HorarioService {

    @Autowired
    private UnidadeCurricularRepository unidadeCurricularRepository;
    @Autowired
    private ProfessorRepository professorRepository;
    @Autowired
    private AmbienteRepository ambienteRepository;

    public HorarioPadrao criarHorarioPadraoVazio(Semestre semestre) {
        return criarHorarioVazio(new HorarioPadrao(), semestre, null);
    }

    public HorarioSemanal criarHorarioSemanalVazio(Semestre semestre, LocalDate segundaFeira) {
        return criarHorarioVazio(new HorarioSemanal(), semestre, segundaFeira);
    }

    public <T extends HorarioBase> T criarHorarioVazio(T horario, Semestre semestre, LocalDate dataInicioSemana) {
        horario.setSemestre(semestre);
        if (horario instanceof HorarioSemanal semanal) {
            semanal.setSemanaReferencia(dataInicioSemana);
        }

        int aulasPorDia = horario.getSemestre().getSubTurma().getTurma().getQuantidadeDeAulasPorDia();

        List<AulasDoDia> dias = new ArrayList<>();

        for (DiasSemanais dia : DiasSemanais.values()) {
            AulasDoDia diaObj = new AulasDoDia();
            diaObj.setDiaDaSemana(dia);
            diaObj.setHorario(horario);

            List<Aula> aulas = new ArrayList<>();
            for (int i = 0; i < aulasPorDia; i++) {
                Aula aula = new Aula();
                aula.setOrdem(i);
                aula.setAulasDia(diaObj);
                aulas.add(aula);
            }
            diaObj.setAulas(aulas);
            dias.add(diaObj);
        }

        horario.setListaDeAulasDoDia(dias);
        return horario;
    }

    @Transactional
    public void preencherHorario(HorarioBase horario, List<AulasDoDiaDTO> aulasDoDiaDTO) {

        for (int i = 0; i < aulasDoDiaDTO.size(); i++) {
            AulasDoDiaDTO aulasDoDiaDTOAtualizada = aulasDoDiaDTO.get(i);
            AulasDoDia aulasDoDiaExistente = horario.getListaDeAulasDoDia().get(i);

            aulasDoDiaExistente.setDiaDaSemana(aulasDoDiaDTOAtualizada.diaDaSemana());

            List<Aula> aulasExistentes = aulasDoDiaExistente.getAulas();

            for (int j = 0; j < aulasDoDiaDTOAtualizada.aulas().size(); j++) {
                AulaDTO aulaDTO = aulasDoDiaDTOAtualizada.aulas().get(j);
                Aula aulaExistente = aulasExistentes.get(j);

                aulaExistente.setOrdem(j);
                aulaExistente.setAulasDia(aulasDoDiaExistente);

                if (aulaDTO.unidadeCurricularId() != null) {
                    unidadeCurricularRepository.findById(aulaDTO.unidadeCurricularId())
                            .ifPresent(aulaExistente::setUnidadeCurricular);
                } else {
                    aulaExistente.setUnidadeCurricular(null);
                }

                if (aulaDTO.professorId() != null) {
                    professorRepository.findById(aulaDTO.professorId())
                            .ifPresent(aulaExistente::setProfessor);
                } else {
                    aulaExistente.setProfessor(null);
                }

                if (aulaDTO.ambienteId() != null) {
                    ambienteRepository.findById(aulaDTO.ambienteId())
                            .ifPresent(aulaExistente::setAmbiente);
                } else {
                    aulaExistente.setAmbiente(null);
                }
            }
        }
    }
}