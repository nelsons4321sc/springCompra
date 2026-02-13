package com.mscompra.service.rabbitmq;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor(onConstructor = @__(@Autowired))
@RequestMapping("/producer")
@RestController
public class Producer {

    private final RabbitTemplate rabbitTemplate;

    private final Queue queue;

    @PostMapping
    public void producer(@RequestBody String playLoad){
        rabbitTemplate.convertAndSend(queue.getName(), playLoad);
    }


}
