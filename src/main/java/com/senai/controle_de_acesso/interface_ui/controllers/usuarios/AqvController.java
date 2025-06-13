package com.senai.controle_de_acesso.interface_ui.controllers.usuarios;

import com.senai.controle_de_acesso.application.dto.usuarios.AqvDTO;
import com.senai.controle_de_acesso.application.dto.usuarios.ProfessorDTO;
import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.AqvService;
import com.senai.controle_de_acesso.application.services.usuarios.ProfessorService;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.OcorrenciaService;
import com.senai.controle_de_acesso.domain.service.OcorrenciaServiceDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aqvs")
public class AqvController {
    @Autowired
    AqvService aqvService;

    @Autowired
    private OcorrenciaServiceDomain ocorrenciaService;

    @PostMapping
    public ResponseEntity<Void> cadastrarAQV(@RequestBody AqvDTO dto){
        aqvService.cadastrarAQV(dto);
        return  ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<AqvDTO>> listarAQVsAtivos() {
        return ResponseEntity.ok(aqvService.listarAQVsAtivos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AqvDTO> listarAQVPorIdAtivo(@PathVariable Long id) {
        return aqvService.listarPorIdAtivo(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> atualizarAQV(@PathVariable Long id, @RequestBody AqvDTO aqvDTO) {
        if(aqvService.atualizarAQV (id, aqvDTO)) {
            return ResponseEntity.ok("AQV atualizado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarAQV(@PathVariable Long id) {
        if(aqvService.deletarAQV(id)) {
            return ResponseEntity.ok("AQV deletado com sucesso!");
        }
        return ResponseEntity.notFound().build();
    }

//    @MessageMapping("/ocorrencia/ciencia")
//    public void darCiencia(@Payload OcorrenciaDTO dto) {
//        ocorrenciaService.confirmarCiencia(dto);
//    }
}
