package com.senai.controle_de_acesso.application.dto.usuarios;
import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;

import java.time.LocalDate;

public record AqvDTO(
        Long id,
        String nome,
        String cpf,
        String telefone,
        LocalDate dataNascimento,
        String email,
        TipoDeUsuario tipoDeUsuario,
        String Status
) {
    public static AqvDTO toDTO(AQV aqv) {
        return new AqvDTO(
                aqv.getId(),
                aqv.getNome(),
                aqv.getCpf(),
                aqv.getTelefone(),
                aqv.getDataNascimento(),
                aqv.getEmail(),
                TipoDeUsuario.AQV,
                aqv.getTipoStatus()
        );
    }

    public AQV fromDTO() {
        AQV aqv = new AQV();

        aqv.setId(id);
        aqv.setNome(nome);
        aqv.setCpf(cpf);
        aqv.setEmail(email);
        aqv.setDataNascimento(dataNascimento);
        aqv.setTelefone(telefone);
        aqv.setStatus(true);
        aqv.setIdAcesso("");
        aqv.setSenha("");
        return aqv;
    }
}
