package com.senai.controle_de_acesso.domain.entities.usuarios;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("PROFRESSORES")
public class Professor extends Usuario {

}
