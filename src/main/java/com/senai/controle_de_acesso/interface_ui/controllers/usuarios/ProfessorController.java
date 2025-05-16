package com.senai.controle_de_acesso.interface_ui.controllers.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.ProfessorDTO;
import com.senai.controle_de_acesso.application.services.usuarios.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professores")
public class ProfessorController {
    @Autowired
    ProfessorService professorService;

    @PostMapping
    public ResponseEntity<Void> cadastrarProfessor(@RequestBody ProfessorDTO dto){
        professorService.cadastrarProfessor(dto);
        return  ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ProfessorDTO>> listarProfessoresAtivos() {
        return ResponseEntity.ok(professorService.listarProfessoresAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorDTO> listarProfessorPorIdAtivo(@PathVariable Long id) {
        return professorService.listarPorIdAtivo(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizarProfessor(@PathVariable Long id, @RequestBody ProfessorDTO profDTO) {
        if(professorService.atualizarProfessor (id, profDTO)) {
            return ResponseEntity.ok("Professor atualizado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarProfessor(@PathVariable Long id) {
        if(professorService.deletarProfessor(id)) {
            return ResponseEntity.ok("Professor deletado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }
}
