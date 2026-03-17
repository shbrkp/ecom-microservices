package com.ecom.notification;


import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import payload.OrderCreatedEvent;

import java.util.Map;

@Service
@Slf4j
public class OrderEventConsumer {
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void handleOrderEvent(String orderCreatedEvent){
        //log.info("Received order event : {}",orderEvent);
        //Long orderId = Long.parseLong(orderEvent.get("orderId").toString());
        log.info("Received order event , orderCreatedEvent: 1");
        log.info("Received order event , orderCreatedEvent: {}",orderCreatedEvent);
//        log.info("Received order event , orderId: {}",orderCreatedEvent.getOrderId());
//        log.info("Received order event , orderStatus: {}",orderCreatedEvent.getOrderStatus());
       /* String orderStatus = orderEvent.get("orderStatus").toString();
        log.info("Received order event , status: {}",orderStatus);*/
    }
}
