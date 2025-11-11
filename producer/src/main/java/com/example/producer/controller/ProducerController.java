package com.example.producer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @GetMapping("/produce/{text}")
    public String produce(@PathVariable String text) {
        kafkaTemplate.send("topic1", "hello " + text + " " + System.currentTimeMillis());
        return "Message was sent";
    }
}
