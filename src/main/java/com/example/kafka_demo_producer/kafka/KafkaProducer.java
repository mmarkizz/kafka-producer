package com.example.kafka_demo_producer.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class KafkaProducer {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducer.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String key, String message){
        logger.info("Attempting to send message - Key: {}, Value: {}", key, message);
        kafkaTemplate.send("course",key, message);
    }

    public void sendAdmin(String message){
        kafkaTemplate.send("admin", message);
    }
}