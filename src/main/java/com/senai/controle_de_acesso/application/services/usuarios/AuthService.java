package com.senai.controle_de_acesso.application.services.usuarios;

import com.senai.controle_de_acesso.domain.entities.usuarios.AQV;
import com.senai.controle_de_acesso.domain.entities.usuarios.Professor;
import com.senai.controle_de_acesso.domain.entities.usuarios.Usuario;
import com.senai.controle_de_acesso.domain.entities.usuarios.aluno.Aluno;
import com.senai.controle_de_acesso.domain.enums.TipoDeUsuario;
import com.senai.controle_de_acesso.domain.repositories.usuarios.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario authenticate(String cpf, String password) {
        return usuarioRepository.findBycpf(cpf)
                .filter(user -> passwordEncoder.matches(password, user.getCpf()))
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));
    }

    public Usuario register(String nome, String cpf, String password, TipoDeUsuario tipoDeUsuario ) {
        Usuario user;
        switch (tipoDeUsuario) {
            case ALUNO -> user = new Aluno();
            case PROFESSOR -> user = new Professor();
            case AQV -> user = new AQV();
            default -> throw new IllegalArgumentException("Tipo de Usuário inválido");
        }
        user.setNome(nome);
        user.setCpf(cpf);
        user.setSenha(passwordEncoder.encode(password));
        user.setTipo(tipoDeUsuario);

        return usuarioRepository.save(user);
    }
}
