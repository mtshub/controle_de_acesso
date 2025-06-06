package com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.JustificativaService;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Justificativa;
import com.senai.controle_de_acesso.domain.enums.StatusDaJustificativa;
import com.senai.controle_de_acesso.domain.service.JustificativaServiceDM;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/justificativas")
public class JustificativaController {

    private final JustificativaService justificativaService;
    private final JustificativaServiceDM justificativaServiceDM;

    @Autowired
    public JustificativaController(JustificativaService justificativaService,
                                   JustificativaServiceDM justificativaServiceDM) {
        this.justificativaService = justificativaService;
        this.justificativaServiceDM = justificativaServiceDM;
    }

    @PostMapping
    public ResponseEntity<?> cadastrarJustificativa(@RequestBody JustificativaDTO dto) {
        try {
            justificativaService.cadastrarJustificativa(dto);
            return ResponseEntity.status(HttpStatus.CREATED).build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return justificativaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<JustificativaDTO>> listarTodas() {
        return ResponseEntity.ok(justificativaService.listarTodas());
    }


    @GetMapping("/pendentes")
    public ResponseEntity<List<JustificativaDTO>> listarTodosAguardando() {
        return ResponseEntity.ok(justificativaServiceDM.listarTodosAguardando());
    }



    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody JustificativaDTO dto) {
        try {
            if (justificativaService.atualizar(id, dto)) {
                return ResponseEntity.ok().build();
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/atraso")
    public ResponseEntity<?> criarJustificativaDoAluno(@RequestBody JustificativaDTO dto) {
        try {
            Justificativa justificativa = justificativaServiceDM.criarJustificativaDoAluno(dto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(JustificativaDTO.toDTO(justificativa));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}