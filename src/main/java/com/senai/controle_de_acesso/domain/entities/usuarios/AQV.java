package com.senai.controle_de_acesso.domain.entities.usuarios;

import jakarta.persistence.*;
import lombok.*;

@Entity
@DiscriminatorValue("AQV")
public class AQV extends Usuario {

}