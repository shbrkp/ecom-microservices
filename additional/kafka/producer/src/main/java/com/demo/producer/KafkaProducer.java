package com.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class KafkaProducer {

    private final KafkaTemplate kafkaTemplate;

    public KafkaProducer(KafkaTemplate kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestParam String message){
        kafkaTemplate.send("my-topic",message);
        return "Message sent : "+message;

    }

    @PostMapping("/sendRider")
    public String sendRiderLocation(@RequestParam String message){
        RiderLocation riderLocation = new RiderLocation("ride123",28.61,77.27);

        kafkaTemplate.send("my-topic-new",riderLocation);
        return "Message sent : "+riderLocation.getRiderId();

    }
}
