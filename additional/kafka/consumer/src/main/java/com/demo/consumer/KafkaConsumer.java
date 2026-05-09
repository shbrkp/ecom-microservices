package com.demo.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
    public void listenMessage1(String message){
        System.out.println("Recieved message consumer 1:"+message);
    }

    @KafkaListener(topics = "my-topic", groupId = "my-new-group")
    public void listenMessage2(String message){
        System.out.println("Recieved message consumer 2:"+message);
    }

    @KafkaListener(topics = "my-topic-new", groupId = "my-new-group-1")
    public void listenRider(RiderLocation riderLocation){
        System.out.println("Received message Rider:"+riderLocation.getRiderId()+":"+riderLocation.getLatitide()+":"+riderLocation.getLongitude());
        Function<String,Integer> getLength = s -> s.length();
        System.out.println(getLength.apply("Hello"));
    }
}
