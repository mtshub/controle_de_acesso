package com.senai.controle_de_acesso.interface_ui.controllers;


import com.senai.controle_de_acesso.application.dto.usuarios.UsuarioDTO;
import com.senai.controle_de_acesso.application.services.UsuarioService;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> cadastrarUsuario(@RequestBody UsuarioDTO dto){
        usuarioService.cadastrarUsuario(dto);
        return  ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }


    /*
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> listarUsuarioPorId(@PathVariable Long id) {
        return usuarioService.listarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDTO usuarioDto) {
        if(usuarioService.atualizarUsuario (id, usuarioDto)) {
            return ResponseEntity.ok("Usuário atualizado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarUsuario(@PathVariable Long id) {
        if(usuarioService.deletarUsuario(id)) {
            return ResponseEntity.ok("Usuario deletado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }*/
}
