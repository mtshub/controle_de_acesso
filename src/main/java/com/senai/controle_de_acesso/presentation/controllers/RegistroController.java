package com.senai.controle_de_acesso.presentation.controllers;

import com.senai.controle_de_acesso.domain.entities.RegistroDeAcesso;
import com.senai.controle_de_acesso.domain.repositories.RegistrosDeAcessoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/registros")
public class RegistroController {
    RegistrosDeAcessoRepository registrosRepository;

    @GetMapping
    public List<RegistroDeAcesso> getRegistros() {
        return registrosRepository.findAll();
    }

    @GetMapping("/{idAcesso}")
    public ResponseEntity<RegistroDeAcesso> getRegistrosPorIdAcesso(@PathVariable Integer idAcesso) {
        Optional<RegistroDeAcesso> registros = registrosRepository.findAllByIdAcesso(idAcesso);
        return registros.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RegistroDeAcesso createRegistroDeAcesso(@RequestBody RegistroDeAcesso registro) {
        return registrosRepository.save(registro);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllRegistros(){
        registrosRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{idAcesso}")
    public ResponseEntity<Void> deleteRegistrosPorIdAcesso(@PathVariable Integer idAcesso) {
        if(registrosRepository.existsById(idAcesso)) {
            registrosRepository.deleteAllById(idAcesso);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return ResponseEntity.notFound().build();
    }
}
