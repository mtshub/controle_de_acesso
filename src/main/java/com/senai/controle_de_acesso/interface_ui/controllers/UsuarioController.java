package com.senai.controle_de_acesso.interface_ui.controllers;


import com.senai.controle_de_acesso.application.dto.usuarios.UsuarioDTO;
import com.senai.controle_de_acesso.application.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void> cadastararUsuario(@RequestBody UsuarioDTO dto){
        usuarioService.cadastrarUsuario(dto);
        return  ResponseEntity.ok().build();
    }


}
