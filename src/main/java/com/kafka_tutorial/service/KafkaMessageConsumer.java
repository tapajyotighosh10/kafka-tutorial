package com.kafka_tutorial.service;

import com.kafka_tutorial.dto.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageConsumer {

    @KafkaListener(topics = "tapajyoti-demo-3", groupId = "my-group")
    public void consume(Customer customer) {
        System.out.println("Consumed message: " + customer);
    }
}
