package com.project.processing_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
    @Autowired
    private KafkaProducerService kafkaProducerService;
    @KafkaListener(topics = "file-processing", groupId = "processing-group")
    public void consume(String message) {
        System.out.println("Processing file: " + message);

        //  Simulate failure
        if (message.contains("fail")) {
            System.out.println("Simulating failure...");
            throw new RuntimeException("Processing failed!");
        }

        // simulate processing
        try {
            Thread.sleep(2000);
        } catch (Exception e) {}

        System.out.println("Processing completed: " + message);
        kafkaProducerService.sendStatus(message + ":COMPLETED");
    }
}