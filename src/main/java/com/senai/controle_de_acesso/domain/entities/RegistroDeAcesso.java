package com.senai.controle_de_acesso.domain.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

//NÃO É MAIS NECESSARIO POIS O OCORRENCIA JÁ FAZ ISSO

@Entity
@Table(name = "registros_acesso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistroDeAcesso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private TipoAcesso tipo;
}