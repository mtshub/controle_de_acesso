package com.senai.controle_de_acesso.domain.repositories.usuarios.aluno;

import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.enums.TipoDeJustificativa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JustificativaRepository extends JpaRepository <Justificativa,Long>{
    Optional<Justificativa> findByAlunoAndTipo(Aluno aluno, TipoDeJustificativa tipo);

    List<Justificativa> findTodasByStatus(StatusDaJustificativa status);


}
