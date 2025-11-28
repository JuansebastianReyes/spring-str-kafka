package com.kafkaTest.str_producer.resources;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kafkaTest.str_producer.services.StringProducerService;

@RestController
@RequestMapping("/producer")
public class StringProducerResource {
    @Autowired
    private StringProducerService stringProducerService;


    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody String message) {
        stringProducerService.sendMessage(message);
        return ResponseEntity.ok().build();
    }
}
