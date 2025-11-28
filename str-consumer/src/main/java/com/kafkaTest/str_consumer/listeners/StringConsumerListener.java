package com.kafkaTest.str_consumer.listeners;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Component;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Component
public class StringConsumerListener {

    @KafkaListener(groupId = "test-group",
        topicPartitions = @TopicPartition(topic = "test-topic", partitions = {"0"}), 
        containerFactory = "validMessageContainerFactory")
    public void listenerOne(String message){
        log.info("Received message: {}", message);
        log.info("LISTENER1 ::: Received message: {}", message);
    }

    @KafkaListener(groupId = "test-group",
        topicPartitions = @TopicPartition(topic = "test-topic", partitions = {"1"}), 
        containerFactory = "validMessageContainerFactory")
    public void listenerTwo(String message){
        log.info("Received message: {}", message);
        log.info("LISTENER2 ::: Received message: {}", message);
    }

    @KafkaListener(groupId = "test-group",
        topics = "test-topic",
        containerFactory = "validMessageContainerFactory")
    public void listenerThree(String message){
        log.info("Received message: {}", message);
        log.info("LISTENER3 ::: Received message: {}", message);
    }


}
