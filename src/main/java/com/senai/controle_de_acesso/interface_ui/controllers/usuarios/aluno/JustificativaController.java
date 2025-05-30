package com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno;


import com.senai.controle_de_acesso.application.dto.usuarios.aluno.JustificativaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.JustificativaService;
import com.senai.controle_de_acesso.domain.service.JustificativaServiceDM;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/justificativa")
public class JustificativaController {

    @Autowired
    JustificativaService justificativaService;

    @Autowired
    JustificativaServiceDM justificativaServiceDM;

    @PostMapping
    public ResponseEntity<Void> cadastrarJustificativa(@RequestBody JustificativaDTO dto){
        justificativaService.cadastrarJustificativa(dto);
        return ResponseEntity.ok().build();
    }



    @GetMapping("/{id}")
    public ResponseEntity<JustificativaDTO> buscarPorId (@PathVariable Long id){
        return justificativaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @GetMapping
    public ResponseEntity<List<JustificativaDTO>> listarTodas (){
        return ResponseEntity.ok(justificativaService.listarTodas());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable Long id, @RequestBody JustificativaDTO dto){
        if (justificativaService.atualizar(id, dto)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();

    }


    public void processarMqtt(String idAcesso, JustificativaDTO dto) {
        System.out.println(idAcesso);
        justificativaServiceDM.criarJustificativaDeAtraso(idAcesso, dto);
    }
}
