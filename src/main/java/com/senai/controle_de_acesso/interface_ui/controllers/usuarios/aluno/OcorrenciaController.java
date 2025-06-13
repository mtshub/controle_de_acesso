package com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno;

import com.senai.controle_de_acesso.application.dto.usuarios.aluno.OcorrenciaDTO;
import com.senai.controle_de_acesso.application.services.usuarios.aluno.OcorrenciaService;
import com.senai.controle_de_acesso.domain.service.OcorrenciaServiceDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ocorrencia")
public class OcorrenciaController {

    @Autowired
    OcorrenciaService ocorrenciaService;

    @Autowired
    OcorrenciaServiceDomain ocorrenciaServiceDomain;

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

    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<List<OcorrenciaDTO>> listarPorAlunoId(@PathVariable Long alunoId) {
        return ResponseEntity.ok(ocorrenciaService.listarPorAlunoId(alunoId));
    }


    @MessageMapping("/ocorrencia/saida")
    public void solicitarSaida(@Payload OcorrenciaDTO dto) {
        ocorrenciaServiceDomain.solicitarSaidaAntecipada(dto);
    }

    @MessageMapping("/ocorrencia/decisao")
    public void decidirSaida(@Payload OcorrenciaDTO dto) {
        ocorrenciaServiceDomain.decidirSaida(dto);
    }

    @MessageMapping("/ocorrencia/ciencia")
    public void darCiencia(@Payload OcorrenciaDTO dto) {
        ocorrenciaServiceDomain.confirmarCiencia(dto);
    }

    public void processarMqtt(String idAcesso) {
        System.out.println(idAcesso);
        ocorrenciaServiceDomain.criarOcorrenciaDeAtraso(idAcesso);
    }
}
