package com.senai.controle_de_acesso.interface_ui.controllers.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.CoordenadorDTO;
import com.senai.controle_de_acesso.application.services.usuarios.CoordenadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coordenadores")
public class CoordenandorController {
    @Autowired
    CoordenadorService service;

    @PostMapping
    public ResponseEntity<Void> cadastrarCoordenador(@RequestBody CoordenadorDTO dto){
        service.cadastrarCoordenador(dto);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<CoordenadorDTO>> listarAtivos(){
        return ResponseEntity.ok(service.listarCoordenadorAtivo());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoordenadorDTO> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizarCoordenador(@PathVariable Long id, @RequestBody  CoordenadorDTO dto){
        if (service.atualizarCoordenador(id, dto)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> inativarCoordenador(@PathVariable Long id) {
        if (service.inativar(id)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
