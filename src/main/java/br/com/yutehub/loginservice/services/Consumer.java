package br.com.yutehub.loginservice.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {


    @KafkaListener(topics = "login-topic", groupId = "login-group")
    public void consume(String message) {
        System.out.println("Received Message in group login-group: " + message);
    }
}
