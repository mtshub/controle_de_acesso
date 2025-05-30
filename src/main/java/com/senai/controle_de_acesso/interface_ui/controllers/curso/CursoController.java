package com.senai.controle_de_acesso.interface_ui.controllers.curso;

import com.senai.controle_de_acesso.application.dto.curso.CursoDTO;
import com.senai.controle_de_acesso.application.services.curso.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @PostMapping
    public ResponseEntity<Void> cadastrarCurso(@RequestBody CursoDTO dto) {
        cursoService.cadastrarCurso(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<CursoDTO>> listarCursos() {
        return ResponseEntity.ok(cursoService.listarCursos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoDTO> listarCursoPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizarCurso(@PathVariable Long id, @RequestBody CursoDTO dto) {
        try {
            cursoService.atualizarCurso(id, dto);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarCurso(@PathVariable Long id) {
        if (cursoService.deletarCurso(id)) {
            return ResponseEntity.ok("Curso deletado com sucesso!!");
        }
        return ResponseEntity.notFound().build();
    }
}