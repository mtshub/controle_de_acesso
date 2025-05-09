package com.senai.controle_de_acesso.interface_ui.controllers.curso;

import com.senai.controle_de_acesso.application.dto.curso.AmbienteDTO;
import com.senai.controle_de_acesso.application.services.curso.AmbienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping
    public ResponseEntity<List<AmbienteDTO>> listarAmbiente (){
        return ResponseEntity.ok(ambienteService.listarAmbiente());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizarAmbiente(@PathVariable Long id, @RequestBody AmbienteDTO dto){
        if (ambienteService.atualizarAmbiente(id, dto)){
            return ResponseEntity.ok("Ambiente atualizado com sucesso!!");
        }
        return ResponseEntity.notFound().build();
    }
}