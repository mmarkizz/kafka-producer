package com.example.kafka_demo_producer.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfiguration {

    @Bean
    public NewTopic coursetopic(){
        return new NewTopic("course", 3, (short)1);
    }

    @Bean
    public NewTopic admintopic(){
        return new NewTopic("admin", 2, (short) 1);
    }

}