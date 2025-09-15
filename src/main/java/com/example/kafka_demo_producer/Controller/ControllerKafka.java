package com.example.kafka_demo_producer.Controller;


import com.example.kafka_demo_producer.kafka.KafkaProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerKafka {

    private final KafkaProducer kafkaProducer;

    public ControllerKafka(KafkaProducer kafkaProducer){
        this.kafkaProducer=kafkaProducer;
    }

    @PostMapping("/kafka")
    public String send(@RequestParam String key, @RequestParam String message){
        kafkaProducer.sendMessage(key, message);
        return "Success";
    }

    @PostMapping("/admin")
    public String sendAdmin(@RequestParam String message){
        kafkaProducer.sendAdmin(message);
        return "Сообщение доставлено админу";
    }
}
