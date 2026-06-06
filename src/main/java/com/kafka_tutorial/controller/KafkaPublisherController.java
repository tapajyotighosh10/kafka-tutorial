package com.kafka_tutorial.controller;


import com.kafka_tutorial.dto.Customer;
import com.kafka_tutorial.service.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer-app")
public class KafkaPublisherController {

    @Autowired
    private KafkaMessagePublisher publisher;

    @PostMapping("/send")
    public ResponseEntity<?> publishMessage(@RequestBody Customer customer){
        try {
                publisher.sendMessageToTopic(customer);

            return ResponseEntity.ok("Message published");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

}
