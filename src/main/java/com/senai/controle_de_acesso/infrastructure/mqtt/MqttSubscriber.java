package com.senai.controle_de_acesso.infrastructure.mqtt;

import com.senai.controle_de_acesso.domain.service.JustificativaServiceDomain;
import com.senai.controle_de_acesso.interface_ui.controllers.usuarios.aluno.OcorrenciaController;
import jakarta.annotation.PostConstruct;
import org.eclipse.paho.client.mqttv3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MqttSubscriber {
    private static final String BROKER = "tcp://localhost:1883";
    private static final String CLIENT_ID = "ServidorJava";
    private static final String TOPICO = "catraca/rfid";

    @Autowired
    private OcorrenciaController ocController;

    @Autowired
    private JustificativaServiceDomain juController;

    @PostConstruct
    public void iniciarMqtt() {
        try {
            MqttClient client = new MqttClient(BROKER, CLIENT_ID);
            client.connect();
            client.subscribe(TOPICO, (topic, msg) -> {
                String payload = new String(msg.getPayload());
                ocController.processarMqtt(payload);
                /*juController.processarMqtt(payload);*/
            });
            System.out.println("Inscrito no tópico MQTT: " + TOPICO);
        } catch (MqttException e) {
            e.printStackTrace();
        }
    }
}

