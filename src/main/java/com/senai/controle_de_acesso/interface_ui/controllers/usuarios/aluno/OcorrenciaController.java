package com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.OcorrenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ocorrencia")
public class OcorrenciaController {
    @Autowired
    OcorrenciaService ocorrenciaService;

    @PostMapping
    public ResponseEntity<Void> cadastrarOcorrencia (@RequestBody OcorrenciaDTO dto){
        ocorrenciaService.cadastrarOcorrencia(dto);
        return ResponseEntity.ok().build();
    }
/*
    @GetMapping("/{id}")
*/
}
