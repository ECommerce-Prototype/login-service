package br.com.yutehub.loginservice.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class Producer {
    @Autowired
    private KafkaTemplate<String, List<String>> kafkaTemplate;

    public void sendMessage(String message) {
        kafkaTemplate.send(Topics.LOGIN_TOPIC.getTopicName(), Collections.singletonList(message));
    }
}
