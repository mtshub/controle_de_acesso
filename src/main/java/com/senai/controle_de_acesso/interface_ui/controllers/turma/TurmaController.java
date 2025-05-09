package com.senai.controle_de_acesso.interface_ui.controllers.turma;

import com.senai.controle_de_acesso.application.dto.turma.TurmaDTO;
import com.senai.controle_de_acesso.application.services.turma.TurmaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/turma")
public class TurmaController {
    @Autowired
    TurmaService turmaService;

    @PostMapping
    public ResponseEntity<Void> cadastrarTurma (@RequestBody TurmaDTO dto){
        turmaService.cadastrarTurma(dto);
        return ResponseEntity.ok().build();
    }
}
