package com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.OcorrenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/{id}")
    public ResponseEntity<OcorrenciaDTO> buscarPorId (@PathVariable Long id){
        return ocorrenciaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @GetMapping
    public ResponseEntity<List<OcorrenciaDTO>> listarTodas (){
        return ResponseEntity.ok(ocorrenciaService.listarTodas());
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar (@PathVariable Long id, @RequestBody OcorrenciaDTO dto){
        if (ocorrenciaService.atualizar(id, dto)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();

    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        if (ocorrenciaService.deletar(id)){
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    public void processarMqtt(String idAcesso) {
        System.out.println(idAcesso);
        ocorrenciaService.criarOcorrenciaDeAtraso(idAcesso);
    }
}
