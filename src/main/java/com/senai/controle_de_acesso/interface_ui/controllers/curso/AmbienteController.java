package com.senai.controle_de_acesso.interface_ui.controllers.curso;

import com.senai.controle_de_acesso.application.dto.curso.AmbienteDTO;
import com.senai.controle_de_acesso.application.services.curso.AmbienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ambientes")
public class AmbienteController{

    @Autowired
    AmbienteService ambienteService;

    @PostMapping
    public ResponseEntity<Void> cadastrarAmbiente(@RequestBody AmbienteDTO dto){
        ambienteService.cadastrarAmbiente(dto);
        return ResponseEntity.ok().build();
    }
}