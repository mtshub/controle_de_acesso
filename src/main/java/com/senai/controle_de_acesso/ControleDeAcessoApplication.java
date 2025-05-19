package com.senai.controle_de_acesso;

import com.senai.controle_de_acesso.infrastructure.mqtt.MqttSubscriber;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ControleDeAcessoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ControleDeAcessoApplication.class, args);
	}
}
