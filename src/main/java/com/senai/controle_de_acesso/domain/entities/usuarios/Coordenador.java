package com.senai.controle_de_acesso.domain.entities.usuarios;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("Coordenacao")
public class Coordenador extends Usuario{
}
