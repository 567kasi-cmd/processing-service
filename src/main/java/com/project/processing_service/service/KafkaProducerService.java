package com.project.processing_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendStatus(String message) {
        kafkaTemplate.send("file-status", message);
        System.out.println("Status sent: " + message);
    }
}
