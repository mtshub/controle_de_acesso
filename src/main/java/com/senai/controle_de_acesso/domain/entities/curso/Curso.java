package com.senai.controle_de_acesso.domain.entities.curso;

import com.senai.controle_de_acesso.domain.enums.TipoDeCurso;
import jakarta.persistence.*;

import java.util.List;
@Entity
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Enumerated(EnumType.STRING)
    private TipoDeCurso tipoDeCurso;

    private Integer cargaHorario;
    private Integer toleranciaMinutos;
    private Integer qtdSemestres;


    @OneToMany(mappedBy = "curso")
    private List<UnidadeCurriculares> unidadeCurriculares;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public TipoDeCurso getTipoDeCurso() {
        return tipoDeCurso;
    }

    public void setTipoDeCurso(TipoDeCurso tipoDeCurso) {
        this.tipoDeCurso = tipoDeCurso;
    }

    public Integer getCargaHorario() {
        return cargaHorario;
    }

    public void setCargaHorario(Integer cargaHorario) {
        this.cargaHorario = cargaHorario;
    }

    public Integer getToleranciaMinutos() {
        return toleranciaMinutos;
    }

    public void setToleranciaMinutos(Integer toleranciaMinutos) {
        this.toleranciaMinutos = toleranciaMinutos;
    }

    public Integer getQtdSemestres() {
        return qtdSemestres;
    }

    public void setQtdSemestres(Integer qtdSemestres) {
        this.qtdSemestres = qtdSemestres;
    }

    public List<UnidadeCurriculares> getUnidadeCurriculares() {
        return unidadeCurriculares;
    }

    public void setUnidadeCurriculares(List<UnidadeCurriculares> unidadeCurriculares) {
        this.unidadeCurriculares = unidadeCurriculares;
    }
}



