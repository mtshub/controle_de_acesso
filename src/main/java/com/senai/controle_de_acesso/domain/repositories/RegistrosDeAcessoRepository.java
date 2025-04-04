package com.senai.controle_de_acesso.domain.repositories;

import com.senai.controle_de_acesso.domain.entities.RegistroDeAcesso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegistrosDeAcessoRepository extends JpaRepository<RegistroDeAcesso, Integer> {
    Optional<RegistroDeAcesso> findAllByIdAcesso(Integer idAcesso);

    void deleteAllById(Integer idAcesso);
}
